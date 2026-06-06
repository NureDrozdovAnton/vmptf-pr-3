ifneq (,$(wildcard ./.env))
    include .env
    export
endif

KOTLINC_PATH ?= kotlinc

guesser:
	$(KOTLINC_PATH) guesser.kt -include-runtime -d guesser.jar
	java -jar guesser.jar

word_counter:
	$(KOTLINC_PATH) word_counter.kt -include-runtime -d word_counter.jar
	java -jar word_counter.jar

duplicate:
	$(KOTLINC_PATH) duplicate.kt -include-runtime -d duplicate.jar
	java -jar duplicate.jar

clean:
	rm -f guesser.jar word_counter.jar duplicate.jar