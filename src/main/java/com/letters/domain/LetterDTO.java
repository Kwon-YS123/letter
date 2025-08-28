package com.letters.domain;

public class LetterDTO {
	// Fields
	private  String  letter_id;
	private  String  letter_title;
	private  String  letter_content;
	private  String  letter_writer;
	
	// Getter / Setter

	public LetterDTO() {
	}
	public String getLetter_id() {
		return letter_id;
	}
	public void setLetter_id(String letter_id) {
		this.letter_id = letter_id;
	}
	public String getLetter_title() {
		return letter_title;
	}
	public void setLetter_title(String letter_title) {
		this.letter_title = letter_title;
	}
	public String getLetter_content() {
		return letter_content;
	}
	public void setLetter_content(String letter_content) {
		this.letter_content = letter_content;
	}
	public String getLetter_writer() {
		return letter_writer;
	}
	public void setLetter_writer(String letter_writer) {
		this.letter_writer = letter_writer;
	}
	
	public LetterDTO(String letter_id, String letter_title, String letter_content, String letter_writer) {
		super();
		this.letter_id = letter_id;
		this.letter_title = letter_title;
		this.letter_content = letter_content;
		this.letter_writer = letter_writer;
	}
	
	// Constructor
	@Override
	public String toString() {
		return "LetterDTO [letter_id=" + letter_id + ", letter_title=" + letter_title + ", letter_content="
				+ letter_content + ", letter_writer=" + letter_writer + "]";
	}
	
	
}
