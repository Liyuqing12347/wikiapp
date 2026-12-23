/* ============================================================
   BIT Wiki - client-side validation
   These checks reduce invalid submissions before the request
   reaches the server (server-side validation still repeats them).
   ============================================================ */

document.addEventListener("DOMContentLoaded", function () {

    // ---- Login form: username and password must be filled ----
    var loginForm = document.getElementById("loginForm");
    if (loginForm) {
        loginForm.addEventListener("submit", function (event) {
            var username = loginForm.username.value.trim();
            var password = loginForm.password.value.trim();
            if (username === "" || password === "") {
                event.preventDefault();
                alert("Please enter both username and password.");
            }
        });
    }

    // ---- Register / Admin form: password and confirm password must match ----
    var passwordForms = document.querySelectorAll(".password-match-form");
    passwordForms.forEach(function (form) {
        form.addEventListener("submit", function (event) {
            var password = form.password.value;
            var confirm = form.confirmPassword.value;
            if (password === "" || confirm === "") {
                event.preventDefault();
                alert("Please fill in both password fields.");
                return;
            }
            if (password !== confirm) {
                event.preventDefault();
                alert("Passwords do not match. Please check again.");
            }
        });
    });

    // ---- Article form: title and content must not be empty ----
    var articleForm = document.getElementById("articleForm");
    if (articleForm) {
        articleForm.addEventListener("submit", function (event) {
            var title = articleForm.title.value.trim();
            var content = articleForm.content.value.trim();
            if (title === "" || content === "") {
                event.preventDefault();
                alert("Title and article content must not be empty.");
            }
        });
    }

    // ---- Delete actions: ask for confirmation before deleting ----
    var confirmLinks = document.querySelectorAll("[data-confirm]");
    confirmLinks.forEach(function (link) {
        link.addEventListener("click", function (event) {
            var message = link.getAttribute("data-confirm") || "Are you sure?";
            if (!confirm(message)) {
                event.preventDefault();
            }
        });
    });

    // ---- Articles page: live filter by keyword in title or content ----
    var searchInput = document.getElementById("articleSearch");
    if (searchInput) {
        searchInput.addEventListener("input", function () {
            var keyword = searchInput.value.trim().toLowerCase();
            var rows = document.querySelectorAll(".article-row");
            rows.forEach(function (row) {
                var text = row.textContent.toLowerCase();
                row.style.display = text.indexOf(keyword) >= 0 ? "" : "none";
            });
        });
    }
});
