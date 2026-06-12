package file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import dao.ProductDao;
import dto.ProductDto;

public class FileProc {
	
	File Products  = new File("C:/tmp/ProductManger/Products.txt");
	
	public void save() {
		if (Products.getParentFile() != null && !Products.getParentFile().exists()) {
	        Products.getParentFile().mkdirs();
	    }
		
		ProductDao dao = ProductDao.getInstance();
		
		try {
			PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(Products)));
			
			for (ProductDto dto : dao.products) {
				pw.println(dto.getpName() + "@" + dto.getpPrice() + "@" + dto.getpStock()
				+ "@" + dto.getSafetyStock() + "@" + dto.getpCategory());
			}
			
			pw.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	public void load() {
		if (Products.getParentFile() != null && !Products.getParentFile().exists()) {
	        Products.getParentFile().mkdirs();
	    }
		
		ProductDao dao = ProductDao.getInstance();
		
		try {
			BufferedReader bw = new BufferedReader(new FileReader(Products));
			String str = "";

				while((str = bw.readLine()) != null) {
					
					String[] split = str.split("@");
					
					dao.products.add(new ProductDto(split[0], Integer.parseInt(split[1]),
									Integer.parseInt(split[2]), Integer.parseInt(split[2]), split[3]));
					
				}
				
				bw.close();
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
