package com.letters.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.letters.domain.LetterDTO;

@Mapper
public interface LetterMapper {

	void insertLetter(LetterDTO letterDTO);

	List<LetterDTO> getLetterList();

	void deleteLetter(LetterDTO letterDTO);

	LetterDTO getLetter(LetterDTO letterDTO);

	void update(LetterDTO letterDTO);

	void insertLetter2(LetterDTO letterDTO);

	LetterDTO getLetterName(String letter_id);

}
