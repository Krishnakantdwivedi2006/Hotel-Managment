// Function to start countdown
  function startTimer(minutes, seconds) {
    let totalSeconds = minutes * 60 + seconds;
    const timerDisplay = document.getElementById("timer");

    const interval = setInterval(() => {
      const mins = Math.floor(totalSeconds / 60);
      const secs = totalSeconds % 60;

      timerDisplay.textContent = 
        `${String(mins).padStart(2, '0')}:${String(secs).padStart(2, '0')}`;

      if (totalSeconds <= 0) {
        clearInterval(interval);
        timerDisplay.textContent = "Food will be served within minutes!";
		
      }

      totalSeconds--;
    }, 1000);
  }

  startTimer(5,0);