import { useState } from "react";
import axios from "axios";
import "./App.css";

import ChatWindow from "./components/ChatWindow";
import ChatForm from "./components/ChatForm";

function App() {
  const [chatMessages, setChatMessages] = useState([]);
  const [chatLoading, setChatLoading] = useState(false);

  const handleSendMessage = async (message) => {
    setChatMessages((current) => [...current, { type: "user", message }]);
    setChatLoading(true);

    try {
      const response = await axios.post("http://localhost:9059/api/chat", { message });
      setChatMessages((current) => [...current, { type: "ai", message: response.data.reply }]);
    } catch (error) {
      const errorMsg = error.response?.data?.message || "Sorry, I couldn't reach the chatbot service right now.";
      setChatMessages((current) => [...current, { type: "ai", message: errorMsg }]);
    } finally {
      setChatLoading(false);
    }
  };

  return (
      <div className="container">
        <div className="page-header">
          <h1>Spring AI</h1>
          <p>Your intelligent coding companion</p>
        </div>

        <div className="app-grid">
          <section className="chat-panel">
            <ChatWindow messages={chatMessages} loading={chatLoading} />
            <ChatForm onSendMessage={handleSendMessage} loading={chatLoading} />
          </section>
        </div>
      </div>
  );
}

export default App;