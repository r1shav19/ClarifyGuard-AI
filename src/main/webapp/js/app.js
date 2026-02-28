document.addEventListener("DOMContentLoaded", () => {
    const threatLinks = document.querySelectorAll(".threat-link");
    const modal = document.getElementById("intervention-modal");
    const returnBtn = document.getElementById("return-btn");

    threatLinks.forEach((link) => {
        link.addEventListener("click", function(event) {
            event.preventDefault();

            const attemptedUrl = this.getAttribute("data-url");

            const formData = new URLSearchParams();
            formData.append("url", attemptedUrl);
            formData.append("location", "Library");
            formData.append("deviceId", "DEV-4F2A");

            fetch("api/security-check", {
                method: "POST",
                body: formData,
                headers: {
                    "Content-Type": "application/x-www-form-urlencoded"
                }
            })
            .then(response => response.json())
            .then(data => {
                if (data.status === "blocked") {
                    document.getElementById("modal-title").innerText = data.title;
                    document.getElementById("modal-explanation").innerText = data.explanation;
                    document.getElementById("modal-teachback").innerText = data.teachBack;
                    document.getElementById("modal-threat-tag").innerText = data.threatTag || "";

                    const socialProofEl = document.getElementById("modal-social-proof");
                    socialProofEl.innerText = data.socialProof || "";
                    socialProofEl.style.display = data.socialProof ? "block" : "none";

                    modal.style.display = "flex";
                } else {
                    alert("Link is safe. Proceeding...");
                }
            })
            .catch(error => console.error("Error connecting to security engine:", error));
        });
    });

    returnBtn.addEventListener("click", () => {
        modal.style.display = "none";
    });
});