package main;

import java.util.InputMismatchException;
import java.util.Scanner;

import dao.ProductDao;

public class Main {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		ProductDao dao = ProductDao.getInstance();
		
		dao.fileLoad();

		while (true) {
			System.out.println("============[ 상품 관리 ]=============");
			System.out.println("|  1. 상품 검색 \t\t\t   |");
			System.out.println("|  2. 상품 판매 \t\t\t   |");
			System.out.println("|  3. 상품 주문 \t\t\t   |");
			System.out.println("|  4. 품목 수정 \t\t\t   |");
			System.out.println("|  5. 품목 추가 \t\t\t   |");
			System.out.println("|  6. 품목 제거 \t\t\t   |");
			System.out.println("|  7. 종료 \t\t\t   |");
			System.out.println("===================================");
			System.out.print("입력 >> ");
			

			try {
				int select = sc.nextInt();
				System.out.println("-----------------------------------");

				if (select == 1) {
					dao.pList();
				}
				
				else if (select == 2) {
					dao.pSell();
				}

				else if (select == 3) {
					dao.pOrder();
				}
				
				else if (select == 4) {
					dao.pUpdate();
				}

				else if (select == 5) {
					dao.pAdd();
				}

				else if (select == 6) {
					dao.pDelete();
				}

				else if (select == 7) {
					dao.fileSave();
					System.out.println("-----------------------------------");
					System.out.println("[시스템을 종료합니다]");
					break;
				}

				else {
					System.out.println("-----------------------------------");
					System.out.println("[선택지 중에 골라주십시오]");
				}

			} catch (InputMismatchException e) {
				System.out.println("-----------------------------------");
				System.out.println("[숫자를 입력해주십시오]");
				sc.nextLine();
			}

		}
		
		
	}
}
