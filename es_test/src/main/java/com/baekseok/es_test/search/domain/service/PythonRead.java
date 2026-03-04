package com.baekseok.es_test.search.domain.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import org.json.JSONArray;
import org.springframework.stereotype.Service;

//파이썬 파일이름을 입력받아서 실행시킨후 결과를 jsonArray로 반환하는 코드
@Service
public class PythonRead {
  public JSONArray pythonRead(String pyName, String... args) throws IOException, InterruptedException {
      // Build the command
      ProcessBuilder processBuilder = new ProcessBuilder();
      processBuilder.command(buildCommand(pyName, args));

      processBuilder.environment().put("PYTHONUTF8", "1");
      processBuilder.environment().put("PYTHONIOENCODING", "utf-8");
      // Merge error stream with output stream
      processBuilder.redirectErrorStream(true);

      // Start the process
      Process process = processBuilder.start();

      // Read output
      StringBuilder output = new StringBuilder();
      try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(),
              StandardCharsets.UTF_8))) {
          String line;
          while ((line = reader.readLine()) != null) {
              output.append(line).append(System.lineSeparator());
          }
      }

      // Wait for process to finish
      int exitCode = process.waitFor();
      String out = output.toString();

      if (exitCode != 0) {
          throw new RuntimeException(
                  "Python script exited with code " + exitCode + "\n--- output ---\n" + out
          );
      }


      return new JSONArray(output.toString().trim());

  }

  // Helper method to build the command array
  private String[] buildCommand(String scriptPath, String... args) {
      String[] command = new String[args.length + 2];
      command[0] = "C:\\Users\\user\\Documents\\workspace-spring-tools-for-eclipse-5.0.1.RELEASE\\es_test\\scripts\\book_env\\Scripts\\python.exe";
      command[1] = scriptPath;
      System.arraycopy(args, 0, command, 2, args.length);
      return command;
  }
}