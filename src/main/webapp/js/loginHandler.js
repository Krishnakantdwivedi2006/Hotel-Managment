
const container = document.querySelector('.container');
const userbtn = document.querySelector('.user-btn');
const adminbtn = document.querySelector('.admin-btn');

adminbtn.addEventListener('click', () =>{
	container.classList.add('active');
});

userbtn.addEventListener('click', () => {
	container.classList.remove('active');
});
document.addEventListener("DOMContentLoaded", function () {
    const form = document.forms["user-form"];

    // Utility functions
    function showError(input, message) {
        const errorElement = input.nextElementSibling;
        errorElement.innerText = message;
        errorElement.style.color = "red";
    }

    function clearError(input) {
        const errorElement = input.nextElementSibling;
        errorElement.innerText = "";
    }

    // Validation rules
    function validateName(input) {
        const nameRegex = /^[A-Za-z]+$/;
        if (!nameRegex.test(input.value.trim())) {
            showError(input, "*Only letters allowed.");
            return false;
        }
        clearError(input);
        return true;
    }

    function validateMobile(input) {
        const mobileRegex = /^[0-9]{10}$/;
        if (!mobileRegex.test(input.value.trim())) {
            showError(input, "*Enter a valid 10-digit number.");
            return false;
        }
        clearError(input);
        return true;
    }

    function validateUsername(input) {
        if (input.value.trim().length < 6) {
            showError(input, "*Username must be at least 6 characters.");
            return false;
        }
        clearError(input);
        return true;
    }

    function validatePassword(input) {
        if (input.value.length < 6) {
            showError(input, "*Password must be at least 6 characters.");
            return false;
        }
        clearError(input);
        return true;
    }

    function validateRepassword(passwordInput, repasswordInput) {
        if (passwordInput.value !== repasswordInput.value) {
            showError(repasswordInput, "*Passwords do not match.");
            return false;
        }
        clearError(repasswordInput);
        return true;
    }

    // Attach real-time listeners
	form.username.addEventListener("input", () => validateUsername(form.username));
    form.mobile.addEventListener("input", () => validateMobile(form.mobile));
    form.user_password.addEventListener("input", () => validatePassword(form.user_password));
    

    // Final form submission check
    form.addEventListener("submit", function (e) {
        const isValid =
            validateMobile(form.mobile) &&
            validateUsername(form.username) &&
            validatePassword(form.user-password) 

        if (!isValid) {
            e.preventDefault(); // stop form from submitting
        }
    });
});