package com.example.utilitihub

import android.content.Context

object StringResources {

    // English strings
    private val englishStrings = mapOf(
        // Common
        "welcome" to "Welcome to Utilitihub",
        "welcome_subtitle" to "Manage your utility accounts, pay bills, and monitor usage all in one place. Get started today!",
        "sign_up" to "Sign Up",
        "log_in" to "Log In",
        "email" to "Email",
        "password" to "Password",
        "confirm_password" to "Confirm Password",
        "full_name" to "Full Name",
        "forgot_password" to "Forgot Password?",
        "reset_password" to "Reset Password",
        "send_reset_link" to "Send Reset Link",
        "back_to_login" to "Back to Login",
        "create_account" to "Create Account",
        "already_have_account" to "Already have an account? ",
        "dont_have_account" to "Don't have an account? ",
        "terms_conditions" to "Terms and Conditions",
        "agree_terms" to "I agree to the ",

        // Dashboard
        "my_utilities" to "My Utilities",
        "welcome_back" to "Welcome back",
        "current_bill" to "Current Bill",
        "usage" to "Usage",
        "quick_actions" to "Quick Actions",
        "pay_bills" to "Pay Bills",
        "view_details" to "View Details",
        "electricity" to "Electricity",
        "water" to "Water",
        "electricity_usage" to "Electricity Usage",
        "water_usage" to "Water Usage",
        "last_30_days" to "Last 30 Days",
        "dashboard" to "Dashboard",

        // Billing
        "billing" to "Billing",
        "current" to "Current",
        "history" to "History",
        "payment_methods" to "Payment Methods",
        "credit_card" to "Credit Card",
        "digital_wallet" to "Digital Wallet",
        "online_banking" to "Online Banking",

        // Usage
        "daily" to "Daily",
        "weekly" to "Weekly",
        "monthly" to "Monthly",
        "electricity_consumption" to "Electricity Consumption",
        "water_consumption" to "Water Consumption",
        "today" to "Today",
        "this_week" to "This week",
        "this_month" to "This month",
        "daily_usage_details" to "Daily Usage Details",
        "weekly_usage_details" to "Weekly Usage Details",
        "monthly_usage_details" to "Monthly Usage Details",
        "total_consumption" to "Total Consumption",
        "average_consumption" to "Average Consumption",
        "peak_usage_time" to "Peak Usage Time",
        "usage_details" to "usage details",

        // Notifications
        "alerts" to "Alerts",
        "all" to "All",
        "unread" to "Unread",
        "alerts_tab" to "Alerts",

        // Support
        "support" to "Support",
        "contact_us" to "Contact Us",
        "submit_ticket" to "Submit a Ticket",
        "submit_feedback" to "Submit Feedback",
        "help" to "Help",
        "faq" to "FAQ",

        // Accounts
        "accounts" to "Accounts",
        "linked_accounts" to "Linked Accounts",
        "add_account" to "Add Account",

        // Link Account
        "link_account" to "Link Account",
        "account_details" to "Enter Your Account Details",
        "account_details_subtitle" to "Provide the necessary information to link your utility account.",
        "account_type" to "Account Type",
        "account_number" to "Account Number",
        "meter_id" to "Meter ID",
        "link_account_button" to "Link Account",

        // Common Actions
        "logout" to "Logout",
        "settings" to "Settings",
        "submit" to "Submit",
        "cancel" to "Cancel",
        "continue" to "Continue",
        "back" to "Back",
        "next" to "Next",
        "save" to "Save",
        "delete" to "Delete",
        "edit" to "Edit",

        // Validation Messages
        "email_required" to "Email is required",
        "invalid_email" to "Please enter a valid email address",
        "password_required" to "Password is required",
        "password_length" to "Password must be at least 6 characters",
        "name_required" to "Full name is required",
        "name_length" to "Name must be at least 2 characters",
        "passwords_dont_match" to "Passwords do not match",
        "accept_terms" to "You must accept the terms and conditions",
        "account_number_required" to "Account number is required",
        "meter_id_required" to "Meter ID is required"
    )

    // Malay strings
    private val malayStrings = mapOf(
        // Common
        "welcome" to "Selamat Datang ke Utilitihub",
        "welcome_subtitle" to "Urus akaun utiliti, bayar bil, dan pantau penggunaan di satu tempat. Mulakan hari ini!",
        "sign_up" to "Daftar",
        "log_in" to "Log Masuk",
        "email" to "E-mel",
        "password" to "Kata Laluan",
        "confirm_password" to "Sahkan Kata Laluan",
        "full_name" to "Nama Penuh",
        "forgot_password" to "Lupa Kata Laluan?",
        "reset_password" to "Tetapkan Semula Kata Laluan",
        "send_reset_link" to "Hantar Pautan Tetapan Semula",
        "back_to_login" to "Kembali ke Log Masuk",
        "create_account" to "Buat Akaun",
        "already_have_account" to "Sudah ada akaun? ",
        "dont_have_account" to "Tiada akaun? ",
        "terms_conditions" to "Terma dan Syarat",
        "agree_terms" to "Saya bersetuju dengan ",

        // Dashboard
        "my_utilities" to "Utiliti Saya",
        "welcome_back" to "Selamat kembali",
        "current_bill" to "Bil Semasa",
        "usage" to "Gunaan",
        "quick_actions" to "Tindakan Pantas",
        "pay_bills" to "Bayar Bil",
        "view_details" to "Lihat Butiran",
        "electricity" to "Elektrik",
        "water" to "Air",
        "electricity_usage" to "Penggunaan Elektrik",
        "water_usage" to "Penggunaan Air",
        "last_30_days" to "30 Hari Lepas",
        "dashboard" to "Papan Pemuka",

        // Billing
        "billing" to "Pembilan",
        "current" to "Semasa",
        "history" to "Sejarah",
        "payment_methods" to "Kaedah Pembayaran",
        "credit_card" to "Kad Kredit",
        "digital_wallet" to "Dompet Digital",
        "online_banking" to "Perbankan Dalam Talian",

        // Usage
        "daily" to "Harian",
        "weekly" to "Mingguan",
        "monthly" to "Bulanan",
        "electricity_consumption" to "Penggunaan Elektrik",
        "water_consumption" to "Penggunaan Air",
        "today" to "Hari Ini",
        "this_week" to "Minggu ini",
        "this_month" to "Bulan ini",
        "daily_usage_details" to "Butiran Penggunaan Harian",
        "weekly_usage_details" to "Butiran Penggunaan Mingguan",
        "monthly_usage_details" to "Butiran Penggunaan Bulanan",
        "total_consumption" to "Jumlah Penggunaan",
        "average_consumption" to "Purata Penggunaan",
        "peak_usage_time" to "Masa Penggunaan Puncak",
        "usage_details" to "butiran penggunaan",

        // Notifications
        "alerts" to "Amaran",
        "all" to "Semua",
        "unread" to "Belum Dibaca",
        "alerts_tab" to "Amaran",

        // Support
        "support" to "Sokongan",
        "contact_us" to "Hubungi Kami",
        "submit_ticket" to "Hantar Tiket",
        "submit_feedback" to "Hantar Maklum Balas",
        "help" to "Bantuan",
        "faq" to "Soalan Lazim",

        // Accounts
        "accounts" to "Akaun",
        "linked_accounts" to "Akaun Terpaut",
        "add_account" to "Tambah Akaun",

        // Link Account
        "link_account" to "Paut Akaun",
        "account_details" to "Masukkan Butiran Akaun Anda",
        "account_details_subtitle" to "Berikan maklumat yang diperlukan untuk memaut akaun utiliti anda.",
        "account_type" to "Jenis Akaun",
        "account_number" to "Nombor Akaun",
        "meter_id" to "ID Meter",
        "link_account_button" to "Paut Akaun",

        // Common Actions
        "logout" to "Log Keluar",
        "settings" to "Tetapan",
        "submit" to "Hantar",
        "cancel" to "Batal",
        "continue" to "Teruskan",
        "back" to "Kembali",
        "next" to "Seterusnya",
        "save" to "Simpan",
        "delete" to "Padam",
        "edit" to "Edit",

        // Validation Messages
        "email_required" to "E-mel diperlukan",
        "invalid_email" to "Sila masukkan alamat e-mel yang sah",
        "password_required" to "Kata laluan diperlukan",
        "password_length" to "Kata laluan mesti sekurang-kurangnya 6 aksara",
        "name_required" to "Nama penuh diperlukan",
        "name_length" to "Nama mesti sekurang-kurangnya 2 aksara",
        "passwords_dont_match" to "Kata laluan tidak sepadan",
        "accept_terms" to "Anda mesti menerima terma dan syarat",
        "account_number_required" to "Nombor akaun diperlukan",
        "meter_id_required" to "ID meter diperlukan"
    )

    fun getString(key: String, context: Context): String {
        val language = LanguageManager.getLanguage(context)
        return when (language) {
            LanguageManager.MALAY -> malayStrings[key] ?: englishStrings[key] ?: key
            else -> englishStrings[key] ?: key
        }
    }

    // Helper function to get string without context (for previews)
    fun getString(key: String, language: String = LanguageManager.ENGLISH): String {
        return when (language) {
            LanguageManager.MALAY -> malayStrings[key] ?: englishStrings[key] ?: key
            else -> englishStrings[key] ?: key
        }
    }
}