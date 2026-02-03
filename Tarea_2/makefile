#Compilador y banderas
CC = gcc
CFLAGS = -Wall -Wextra -std=c11 -g

#Archivos fuente del codigo y regla para crear objetos
SRCS = main.c tablero.c entidades.c armas.c spawn.c
OBJS = $(SRCS:.c=.o)

#Nombre para ejecutable
TARGET = juego
# Regla por defecto
all: $(TARGET)
#Reglas para generar el ejecutable
$(TARGET): $(OBJS)
	$(CC) $(CFLAGS) $(OBJS) -o $(TARGET)

# Regla genérica para compilar
%.o: %.c %.h main.h
	$(CC) $(CFLAGS) -c $< -o $@

# Limpiar
clean:
	rm -f $(OBJS) $(TARGET)

# Forzar recompilación
rebuild: clean all
