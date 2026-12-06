package com.example.myhelper

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myhelper.databinding.ActivityAuthBinding

class AuthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthBinding
    private var selectedRole = "CUSTOMER" // Default: "CUSTOMER" or "PROVIDER"
    private var currentLanguageIndex = 0
    private val languages = listOf("EN", "मराठी", "हिंदी")
    private var resendTimer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRoleSelector()
        setupLanguageSwitcher()
        setupPhoneActions()
        setupOtpInputs()
        setupGoogleSignInAction()
    }

    // 1. Role Selection Action (Customer vs Mechanic)
    private fun setupRoleSelector() {
        binding.toggleRoleGroup.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (isChecked) {
                when (checkedId) {
                    R.id.btnRoleCustomer -> {
                        selectedRole = "CUSTOMER"
                        binding.tvWelcomeTitle.text = "Need a Mechanic Fast?"
                        binding.btnGoogleSignIn.visibility = View.VISIBLE
                        binding.layoutDivider.visibility = View.VISIBLE
                    }
                    R.id.btnRoleProvider -> {
                        selectedRole = "PROVIDER"
                        binding.tvWelcomeTitle.text = "Mechanic Partner Login"
                        // Simplify UI for mechanics: hide Google/Email clutter if desired
                        binding.btnGoogleSignIn.visibility = View.GONE
                        binding.layoutDivider.visibility = View.GONE
                    }
                }
            }
        }
    }

    // 2. Vernacular Language Switch Action
    private fun setupLanguageSwitcher() {
        binding.btnLanguageSwitch.setOnClickListener {
            currentLanguageIndex = (currentLanguageIndex + 1) % languages.size
            val lang = languages[currentLanguageIndex]
            binding.btnLanguageSwitch.text = lang

            when (lang) {
                "मराठी" -> {
                    binding.tvPhonePrompt.text = "तुमचा १० अंकी मोबाईल नंबर टाका"
                    binding.btnGetOtp.text = "OTP मिळवा"
                    binding.btnVerifyOtp.text = "OTP तपासा आणि लॉगिन करा"
                }
                "हिंदी" -> {
                    binding.tvPhonePrompt.text = "अपना 10 अंकों का मोबाइल नंबर डालें"
                    binding.btnGetOtp.text = "OTP प्राप्त करें"
                    binding.btnVerifyOtp.text = "सत्यापित करें और लॉगिन करें"
                }
                else -> {
                    binding.tvPhonePrompt.text = "Enter your 10-digit Mobile Number"
                    binding.btnGetOtp.text = "Get OTP"
                    binding.btnVerifyOtp.text = "Verify & Login"
                }
            }
        }
    }

    // 3. Phone Number Validation & Get OTP Backend Trigger
    private fun setupPhoneActions() {
        binding.btnGetOtp.setOnClickListener {
            val phone = binding.etPhoneNumber.text.toString().trim()
            if (phone.length != 10) {
                binding.tilPhoneNumber.error = "Enter valid 10-digit number"
                return@setOnClickListener
            }
            binding.tilPhoneNumber.error = null
            triggerBackendSendOtp(phone, selectedRole)
        }

        binding.btnEditNumber.setOnClickListener {
            resendTimer?.cancel()
            binding.layoutOtpStep.visibility = View.GONE
            binding.layoutPhoneStep.visibility = View.VISIBLE
        }

        binding.btnResendOtp.setOnClickListener {
            val phone = binding.etPhoneNumber.text.toString().trim()
            triggerBackendSendOtp(phone, selectedRole)
        }
    }

    // 4. Segmented 4-Box OTP Auto-Advance & Verify Action
    private fun setupOtpInputs() {
        val boxes = listOf(binding.etOtp1, binding.etOtp2, binding.etOtp3, binding.etOtp4)

        for (i in boxes.indices) {
            boxes[i].addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    if (s?.length == 1 && i < boxes.size - 1) {
                        boxes[i + 1].requestFocus()
                    } else if (s?.isEmpty() == true && i > 0) {
                        boxes[i - 1].requestFocus()
                    }
                    // Auto-submit when 4th digit is typed
                    if (boxes.all { it.text.length == 1 }) {
                        val fullOtp = boxes.joinToString("") { it.text.toString() }
                        triggerBackendVerifyOtp(fullOtp)
                    }
                }
                override fun afterTextChanged(s: Editable?) {}
            })
        }

        binding.btnVerifyOtp.setOnClickListener {
            val fullOtp = boxes.joinToString("") { it.text.toString() }
            if (fullOtp.length == 4) {
                triggerBackendVerifyOtp(fullOtp)
            } else {
                Toast.makeText(this, "Enter 4-digit OTP", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // 5. Google One-Tap Action
    private fun setupGoogleSignInAction() {
        binding.btnGoogleSignIn.setOnClickListener {
            triggerBackendGoogleAuth(selectedRole)
        }
    }

    // --- BACKEND HOOKS (Attach Firebase / REST API Here) ---

    private fun triggerBackendSendOtp(phone: String, role: String) {
        binding.progressAuth.visibility = View.VISIBLE
        // TODO: Attach Firebase PhoneAuthProvider or REST /send-otp API here
        // On Success Callback:
        binding.progressAuth.visibility = View.GONE
        binding.layoutPhoneStep.visibility = View.GONE
        binding.layoutOtpStep.visibility = View.VISIBLE
        binding.tvOtpSentTo.text = "OTP sent to +91 $phone"
        binding.etOtp1.requestFocus()
        startResendCountdown()
    }

    private fun triggerBackendVerifyOtp(otpCode: String) {
        binding.progressAuth.visibility = View.VISIBLE
        // TODO: Attach Firebase signInWithCredential or REST /verify-otp API here
        // On Success Callback:
        binding.progressAuth.visibility = View.GONE
        saveSessionAndNavigate(selectedRole)
    }

    private fun triggerBackendGoogleAuth(role: String) {
        binding.progressAuth.visibility = View.VISIBLE
        // TODO: Attach Google Credential Manager / Firebase GoogleAuthProvider here
        // On Success Callback:
        binding.progressAuth.visibility = View.GONE
        saveSessionAndNavigate(role)
    }

    private fun saveSessionAndNavigate(role: String) {
        val prefs = getSharedPreferences("AppSession", Context.MODE_PRIVATE)
        prefs.edit().putString("USER_ROLE", role).putBoolean("IS_LOGGED_IN", true).apply()

        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }

    private fun startResendCountdown() {
        binding.btnResendOtp.isEnabled = false
        resendTimer?.cancel()
        resendTimer = object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                binding.tvResendTimer.text = "Resend OTP in 00:${millisUntilFinished / 1000}"
            }
            override fun onFinish() {
                binding.tvResendTimer.text = "Didn't receive code?"
                binding.btnResendOtp.isEnabled = true
            }
        }.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        resendTimer?.cancel()
    }
}