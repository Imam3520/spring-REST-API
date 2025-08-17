package com.ImamKhan.ECommerce.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileServiceImpl implements FileService {

	@Override
	public String uploadImage(MultipartFile file, String path) {
		
		String originalFilename = file.getOriginalFilename();
		
		String extension = originalFilename.substring(originalFilename.lastIndexOf('.'));
		
		String fileName = UUID.randomUUID().toString();
		
		String newFileName = fileName+extension;
		
		String fileNameWithPath = path+File.separator+newFileName;
		
		File folder = new File(path);
		
		if(!folder.exists())
		{
			folder.mkdirs();
		}
		
		try {
			Files.copy(file.getInputStream(), Paths.get(fileNameWithPath));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return newFileName;
	}

	@Override
	public InputStream getImage(String path, String name) {
		
		String fullPath = path+File.separator+name;
		
		FileInputStream image = null;
		
		try {
			 image = new FileInputStream(fullPath);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return image;
	}
	
	

}
