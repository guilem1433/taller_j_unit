@echo off
rem Compila SUS pruebas y las ejecuta contra la version DEFECTUOSA (ya compilada en defectuosa\).
rem Ejecutar dentro de esta carpeta. Requiere JDK 17 o superior y lib\junit-platform-console-standalone.jar
chcp 65001 >nul
if not exist lib\junit-platform-console-standalone.jar (
  echo FALTA lib\junit-platform-console-standalone.jar. Lea LEEME.txt, paso 2.
  exit /b 1
)
if exist out rmdir /s /q out
mkdir out
javac -encoding UTF-8 -cp lib\junit-platform-console-standalone.jar;defectuosa -d out test\*.java
if errorlevel 1 (echo NO COMPILA: lea el primer error y corrija & exit /b 1)
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -jar lib\junit-platform-console-standalone.jar execute --class-path out;defectuosa --select-class CalculadoraNotasTest --details=tree --disable-banner
