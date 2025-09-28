console.log("registerCheck");
document.addEventListener("DOMContentLoaded", function () {
    const form = document.forms["registerForm"];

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
		
		const nameRegex = /^[A-Za-z]+(?: [A-Za-z]+)*$/;
		if (!nameRegex.test(input.value.trim())) {
		showError(input, "*Only letters and single spaces allowed.");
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
    form.fullname.addEventListener("input", () => validateName(form.fullname));
    form.mobile.addEventListener("input", () => validateMobile(form.mobile));
    form.username.addEventListener("input", () => validateUsername(form.username));
    form.password.addEventListener("input", () => validatePassword(form.password));
    form.repassword.addEventListener("input", () =>
        validateRepassword(form.password, form.repassword)
    );

    // Final form submission check
    form.addEventListener("submit", function (e) {
        const isValid =
            validateName(form.fullname) &&
            validateMobile(form.mobile) &&
            validateUsername(form.username) &&
            validatePassword(form.password) &&
            validateRepassword(form.password, form.repassword);

        if (!isValid) {
            e.preventDefault(); // stop form from submitting
        }
    });
});