// Function to start countdown
function startTimer(minutes, seconds) {
	let totalSeconds = (minutes * 60) + seconds;
	const timerDisplay = document.getElementById("timer");

	const interval = setInterval(() => {
		const mins = Math.floor(totalSeconds / 60);
		const secs = totalSeconds % 60;

		timerDisplay.textContent =
			`${String(mins).padStart(2, '0')}:${String(secs).padStart(2, '0')}`;

		if (totalSeconds <= 10) {
			timerDisplay.textContent = "Food will be served within minutes!";

		}
		if (totalSeconds <= 0) {
			clearInterval(interval);
			window.location.href = 'index.jsp';

		}


		totalSeconds--;
	}, 1000);
}

startTimer(5, 0);