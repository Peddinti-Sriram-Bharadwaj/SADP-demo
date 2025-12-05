#!/bin/bash

# Run Core
# Classpath must include:
# 1. The compiled core classes (build/core)
# 2. The compiled contract classes (build/contract) - needed because Core uses IQuestionPlugin interface
java -cp build/core:build/contract core.CoreApp
