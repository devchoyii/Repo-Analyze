# AI Repo Analyzer

AI-powered backend service that analyzes GitHub repositories.

## Features
- Clone GitHub repository
- Extract Java source files
- AI-based code review
- REST API for analysis

## Tech Stack
- Spring Boot
- OpenAI API
- WebClient
- JGit

## API Test

POST /analyze

Request

{
  "repoUrl": "https://github.com/spring-projects/spring-petclinic"
}

Response

{
  "summary": "...",
  "issues": [...],
  "suggestions": [...]
}

## Run

export OPENAI_API_KEY=YOUR_KEY

./gradlew bootRun
