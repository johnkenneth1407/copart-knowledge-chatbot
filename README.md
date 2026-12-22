# Copart Knowledge Chatbot

An AI-powered knowledge assistant built using **Java, Spring Boot, Google Gemini API and Retrieval-Augmented Generation (RAG)**.

The chatbot allows users to ask questions about internal knowledge documents and receive contextual answers generated using retrieved information.

## Project Overview

The Copart Knowledge Chatbot demonstrates how an AI-powered assistant can retrieve relevant information from a collection of knowledge documents and use a Large Language Model to generate natural-language responses.

## Technologies Used

- Java 21
- Spring Boot 3.5.16
- Google Gemini API
- Maven
- HTML, CSS and JavaScript
- Retrieval-Augmented Generation (RAG)
- Vector embeddings and cosine similarity

## Architecture

The application follows this workflow:

1. **Knowledge Base Loading:** Reads knowledge documents from the resources folder.
2. **Text Chunking:** Splits documents into smaller text segments.
3. **Embedding Generation:** Generates vector embeddings for the text chunks.
4. **Vector Storage:** Stores the embeddings for retrieval.
5. **Semantic Retrieval:** Compares the user's question with stored embeddings using cosine similarity.
6. **AI Response Generation:** Sends the retrieved context and question to Gemini.
7. **Frontend Display:** Displays the generated response through the chatbot interface.

## Project Structure

```text
src/
 └── main/
     ├── java/com/example/demo/
     │   ├── controller/
     │   ├── model/
     │   └── service/
     └── resources/
         ├── knowledge-base/
         ├── static/
         │   └── index.html
         └── application.properties
```

## Setup and Installation

### Prerequisites

- Java 21
- Git
- Google Gemini API key

### 1. Clone the repository

```bash
git clone https://github.com/johnkenneth1407/copart-knowledge-chatbot.git
cd copart-knowledge-chatbot
```

### 2. Configure the API key

Set your Gemini API key as an environment variable.

**Windows PowerShell:**

```powershell
$env:GOOGLE_API_KEY = "YOUR_GEMINI_API_KEY"
```

Never commit your actual API key to GitHub.

### 3. Run the application

```powershell
.\mvnw.cmd spring-boot:run
```

### 4. Open the chatbot

Visit:

```text
http://localhost:8081/
```

## API Endpoint

**POST** `/api/chat`

Example request:

```json
{
  "question": "What is the work from home policy?"
}
```

The application returns an AI-generated answer along with the relevant source documents.

## Knowledge Base

The demonstration knowledge base includes documents covering:

- Employee Benefits
- Expense Policy
- IT Support Policy
- Leave Policy
- Security Awareness
- Travel Policy
- Work From Home Policy

**Note:** The included policy documents are fictional demonstration data and are not official Copart policies.

## Future Improvements

- Persistent vector database integration
- Improved retrieval accuracy and relevance filtering
- Conversation history and memory
- User authentication and access control
- Cloud deployment
- Document upload functionality

## Author

**John Kenneth**

GitHub: https://github.com/johnkenneth1407

---

*Developed as a knowledge chatbot demonstration project using Java Spring Boot, Gemini API and RAG.*
