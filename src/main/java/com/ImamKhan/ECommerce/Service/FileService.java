package com.ImamKhan.ECommerce.Service;

import java.io.InputStream;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {
	
//	to upload image
	String uploadImage(MultipartFile file, String path);
	
	InputStream getImage(String path, String name);

}
