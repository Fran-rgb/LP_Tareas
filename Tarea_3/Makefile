# Compilador y banderas
JC = javac
JR = java

# Directorios
SRC_DIR = .
BIN_DIR = bin

# Archivos fuente (.java en todas las carpetas)
SRC = $(wildcard $(SRC_DIR)/*.java) \
      $(wildcard $(SRC_DIR)/objetos/*.java) \
      $(wildcard $(SRC_DIR)/entorno/*.java) \
      $(wildcard $(SRC_DIR)/player/*.java)

# Clase principal
MAIN = Main

all: build

build:
	@mkdir -p $(BIN_DIR)
	@$(JC) -d $(BIN_DIR) $(SRC)

run: build
	@$(JR) -cp $(BIN_DIR) $(MAIN)

clean:
	@rm -rf $(BIN_DIR)
