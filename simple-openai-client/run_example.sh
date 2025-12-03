#!/bin/bash

# Run example for Simple OpenAI Java Client
# Note: You need to set OPENAI_API_KEY environment variable to run the example

echo "Running Simple OpenAI Java Client example..."

if [ -z "$OPENAI_API_KEY" ]; then
    echo "Warning: OPENAI_API_KEY environment variable is not set."
    echo "The example will run but API calls will fail without a valid key."
    echo "To set the key: export OPENAI_API_KEY='your-actual-api-key-here'"
fi

# Run the example
java -cp "classes:lib/*" com.example.openai.Example

echo "Example completed!"