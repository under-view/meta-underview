# Shamefully stolen from google A.I

COMMAND_FINISHED=1

resize_console() {
	old_stty=$(stty -g)
	stty raw -echo min 0 time 5
	printf '\0337\033[r\033[999;999H\033[6n\0338' > /dev/tty
	IFS='[;R' read -r _ rows cols _ < /dev/tty
	stty "$old_stty"
	stty cols "$cols" rows "$rows"
}


pre_commands() {
	if [[ $COMMAND_FINISHED -eq 1 ]]; then
		COMMAND_FINISHED=0
		resize_console
	fi
}


post_commands() {
	COMMAND_FINISHED=1
}


# If logging in via serial TTY
if [[ $(tty) == /dev/tty* ]]; then
	# Execute pre_commands function before each command.
	trap 'pre_commands' DEBUG

	# Execute post_commands function after each command.
	PROMPT_COMMAND="post_commands"
fi
