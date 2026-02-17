package com.example.app.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class Member {

	private Integer id;
	
	@NotBlank(message = "ニックネームを入力してください")
	@Size(max = 20, message = "20字以内で入力してください")
	private String name;
	
	@NotBlank(message = "ログインIDを入力してください")
	@Size(max = 20, message = "20字以内で入力してください")
	private String loginId;
	
	@NotBlank(message = "パスワードを入力してください")
	@Size(min = 5, max = 20,message = "パスワードは5字以上20字以内で入力してください。")
	private String loginPass;
	
	
	
}
