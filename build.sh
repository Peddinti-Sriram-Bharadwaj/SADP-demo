#!/bin/bash

# Clean
rm -rf build
rm -rf dist
mkdir -p build/contract build/plugins build/core dist/plugins dist/patches

# 1. Compile Contract
echo "Compiling Contract..."
javac -d build/contract src/contract/IQuestionPlugin.java

# 2. Compile Plugins (Classpath includes contract)
echo "Compiling Plugins..."
javac -cp build/contract -d build/plugins src/plugins/McqPlugin.java
javac -cp build/contract -d build/plugins src/plugins/MathPlugin.java
javac -cp build/contract -d build/plugins src/plugins/AsciiArtPlugin.java
javac -cp build/contract -d build/plugins src/plugins/BuggyPlugin.java
javac -cp build/contract -d build/plugins src/plugins/FixedPlugin.java

# 3. Package Plugins into JARs
echo "Packaging Plugins..."
cd build/plugins

# Standard Plugins
jar -cvf ../../dist/plugins/mcq-plugin.jar plugins/McqPlugin.class
jar -cvf ../../dist/plugins/math-plugin.jar plugins/MathPlugin.class
jar -cvf ../../dist/plugins/ascii-plugin.jar plugins/AsciiArtPlugin.class

# Buggy Demo Plugins
# The Buggy one goes into main plugins dir initially (or storage)
jar -cvf ../../dist/plugins/buggy-plugin.jar plugins/BuggyPlugin.class

# The Fixed one goes into 'patches' dir, but we name it same as buggy plugin to simulate a replacement?
# Or we just name it fixed-plugin.jar. Let's name it fixed-plugin.jar for clarity in the folder, 
# but in the demo we can overwrite.
jar -cvf ../../dist/patches/fixed-plugin.jar plugins/FixedPlugin.class

cd ../..

# 4. Compile Core (Classpath includes contract)
echo "Compiling Core..."
javac -cp build/contract -d build/core src/core/*.java

echo "Build Complete."
