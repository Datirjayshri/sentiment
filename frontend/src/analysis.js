const handleAnalyzeBackend = async (text, setResult) => {
  try {
    const response = await fetch("http://localhost:8080/api/sentiment", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ text }),
    });
    const data = await response.json();

    // Set sentiment and emoji
    setResult(data.sentiment);
    setEmoji(
      data.sentiment === "Positive"
        ? "😊"
        : data.sentiment === "Negative"
        ? "☹️"
        : "😐"
    );
  } catch (error) {
    console.error("Error analyzing sentiment:", error);
    setResult("Error");
    setEmoji("😐"); // fallback emoji in case of error
  }
};
