#include <stdio.h>
#include <conio.h>
#include <stdlib.h>
#include <windows.h>

#define WIDTH 20
#define HEIGHT 10

int main() {
    int x = WIDTH / 2, y = HEIGHT / 2; // Snake head
    int dx = 1, dy = 0;                 // Initial direction
    char board[HEIGHT][WIDTH];
    
    while (1) {
        // Clear board
        for(int i = 0; i < HEIGHT; i++)
            for(int j = 0; j < WIDTH; j++)
                board[i][j] = ' ';
        
        board[y][x] = 'O'; // Snake head
        
        // Draw board
        system("cls"); // clear console
        for(int i = 0; i < HEIGHT; i++) {
            for(int j = 0; j < WIDTH; j++)
                printf("%c", board[i][j]);
            printf("\n");
        }
        
        // Input
        if (_kbhit()) {
            char key = _getch();
            if (key == 'w') { dx = 0; dy = -1; }
            if (key == 's') { dx = 0; dy = 1; }
            if (key == 'a') { dx = -1; dy = 0; }
            if (key == 'd') { dx = 1; dy = 0; }
        }

        // Move snake
        x += dx;
        y += dy;

        // Check collision
        if (x < 0 || x >= WIDTH || y < 0 || y >= HEIGHT) {
            printf("Game Over!\n");
            break;
        }

        Sleep(200); // control speed
    }
    return 0;
}
