#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>

int main() {
  printf("Meu programa em C está sendo executado!\n");

  // Faz uma system call para o comando "ls".
  int status = system("ls");

  // Verifica o status da system call.
  if (status == -1) {
    perror("Erro ao executar o comando ls");
    return 1;
  }

  sleep(60);

  return 0;
}
