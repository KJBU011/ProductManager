package dao;

import java.util.InputMismatchException;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

import dto.ProductDto;
import file.FileProc;

public class ProductDao implements ProductDaoInterface {

	public static ProductDao dao = null;

	Scanner sc = new Scanner(System.in);

	public List<ProductDto> products = new LinkedList<ProductDto>();
	
	FileProc fl = new FileProc();

	private ProductDao() {
//		File 생성 전 더미 데이터
//		dummyData();
	}

	public static ProductDao getInstance() {
		if (dao == null) {
			dao = new ProductDao();
		}
		return dao;
	}

	@Override
	public void pList() {
		while (true) {
			boolean find = false;
			try {
				System.out.println("============[ 상품 검색 ]============");
				System.out.println("1. 상품 목록 요약");
				System.out.println("2. 상품 이름 검색");
				System.out.println("3. 상품 가격 검색");
				System.out.println("4. 상품 재고 검색");
				System.out.println("5. 상품 종류 검색");
				System.out.println("6. 이전 메뉴로 돌아가기");
				System.out.println("===================================");
				System.out.print("입력 >> ");

				int selectS = sc.nextInt();
				System.out.println("-----------------------------------");
				
				if(selectS == 1) {
					dashboard();
				} else if(selectS == 2) {
					System.out.print("[검색할 이름] >> ");
					String nameS = sc.next();
					System.out.println("-----------------------------------");
					for (ProductDto dto : products) {
						if(dto.getpName().equals(nameS)) {
							printInfo(dto);
							find = true;
						}
					}
				} else if(selectS == 3) {
					System.out.print("[검색할 가격] >> ");
					int priceP = sc.nextInt();
					System.out.println("-----------------------------------");
					for (ProductDto dto : products) {
						if(dto.getpPrice() == priceP) {
							printInfo(dto);
							find = true;
						}
					}
				} else if(selectS == 4) {
					System.out.print("[검색할 재고] >> ");
					int stockP = sc.nextInt();
					System.out.println("-----------------------------------");
					for (ProductDto dto : products) {
						if(dto.getpStock() == stockP) {
							printInfo(dto);
							find = true;
						}
					}
				} else if(selectS == 5) {
					System.out.print("[검색할 종류] >> ");
					String cateS = sc.next();
					System.out.println("-----------------------------------");
					for (ProductDto dto : products) {
						if(dto.getpCategory().equals(cateS)) {
							printInfo(dto);
							find = true;
						}
					}
				} else if(selectS == 6) {
					System.out.println("-----------------------------------");
					System.out.println("[메뉴로 돌아갑니다]");
					break;
				} else {
					System.out.println("-----------------------------------");
					System.out.println("[선택지 중에 골라주십시오]");
				}

			} catch (InputMismatchException e) {
				System.out.println("-----------------------------------");
				System.out.println("[숫자로 입력해주십시오]");
				sc.nextLine();
			}
		}
	}

	@Override
	public void pSell() {
		while (true) {
			try {
				System.out.println("============[ 상품 판매 ]=============");
				System.out.println("1. 판매 상품 입력");
				System.out.println("2. 상품 목록 요약");
				System.out.println("2. 메뉴로 돌아가기");
				System.out.println("===================================");
				System.out.print("입력 >> ");

				int selectS = sc.nextInt();
				System.out.println("-----------------------------------");

				if (selectS == 1) {
					discountPr();
				} else if (selectS == 2) {
					dashboard();
				} else if (selectS == 3) {
					System.out.println("-----------------------------------");
					System.out.println("[메뉴로 돌아갑니다]");
					break;
				} else {
					System.out.println("-----------------------------------");
					System.out.println("[선택지 중에 골라주십시오]");
				}

			} catch (InputMismatchException e) {
				System.out.println("-----------------------------------");
				System.out.println("[숫자로 입력해주십시오]");
				sc.nextLine();
			}

		}

	}

	@Override
	public void pOrder() {
		while (true) {
			int num = 1;
			try {
				System.out.println("============[ 상품 주문 ]=============");

				for (ProductDto dto : products) {
					if (dto.getpStock() < dto.getSafetyStock() && num == 1) {
						System.out.println("[재고가 부족한 상품이 있습니다]");
						System.out.println("-----------------------------------");
					}
					if (dto.getpStock() < dto.getSafetyStock()) {
						System.out.print(num + ". " + dto.getpName());
						System.out.println("  (재고 : " + dto.getpStock() + "개 / 안전 재고 : " + dto.getSafetyStock() + "개)");
						num++;
					}
				}
				System.out.println("-----------------------------------");
				System.out.println("1. 주문 상품 입력");
				System.out.println("2. 상품 목록 요약");
				System.out.println("3. 메뉴로 돌아가기");
				System.out.println("===================================");
				System.out.print("입력 >> ");

				int selectO = sc.nextInt();
				System.out.println("-----------------------------------");

				if (selectO == 1) {
					countPr();
				} else if (selectO == 2) {
					dashboard();
				} else if (selectO == 3) {
					System.out.println("-----------------------------------");
					System.out.println("[메뉴로 돌아갑니다]");
					break;
				} else {
					System.out.println("-----------------------------------");
					System.out.println("[선택지 중에 골라주십시오]");
				}

			} catch (InputMismatchException e) {
				System.out.println("-----------------------------------");
				System.out.println("[숫자로 입력해주십시오]");
				sc.nextLine();
			}

		}

	}

	@Override
	public void pUpdate() {
		while (true) {
			try {
				System.out.println("============[ 품목 수정 ]=============");
				System.out.println("1. 수정 품목 입력");
				System.out.println("2. 상품 목록 요약");
				System.out.println("3. 메뉴로 돌아가기");
				System.out.println("===================================");
				System.out.print("입력 >> ");

				int selectN = sc.nextInt();
				System.out.println("-----------------------------------");

				if (selectN == 1) {
					boolean find = false;
					System.out.print("[상품 이름] : ");
					String namePr = sc.next();
					for (ProductDto dto : products) {
						if (dto.getpName().equals(namePr)) {
							find = true;
							while (true) {
								try {
									System.out.println("============[ 상품 정보 ]============");
									printInfo(dto);
									System.out.println("-----------------------------------");
									System.out.println("1. 상품 가격 수정");
									System.out.println("2. 상품 재고 수정");
									System.out.println("3. 상품 이름 수정");
									System.out.println("4. 상품 안전 재고 수정");
									System.out.println("5. 상품 종류 수정");
									System.out.println("6. 이전 메뉴로 돌아가기");
									System.out.println("===================================");
									System.out.print("입력 >> ");

									int selectU = sc.nextInt();
									System.out.println("-----------------------------------");

									if (selectU == 1) {
										while (true) {
											try {
												System.out.println("[{" + dto.getpName() + "}] 의 현재 가격 : "
														+ dto.getpPrice() + "원]");
												System.out.print("[수정할 가격] >> ");
												int upPrice = sc.nextInt();
												System.out.println("-----------------------------------");
												dto.setpPrice(upPrice);
												System.out.println("[{" + dto.getpName() + "} 의 가격이 " + dto.getpPrice()
														+ "원으로 변경되었습니다]");
												System.out.println("-----------------------------------");
												break;
											} catch (InputMismatchException e) {
												System.out.println("-----------------------------------");
												System.out.println("[숫자로 입력해주십시오]");
												sc.nextLine();
											}
										}

									} else if (selectU == 2) {
										while (true) {
											try {
												System.out.println("[{" + dto.getpName() + "} 의 현재 재고 : "
														+ dto.getpStock() + "개]");
												System.out.print("[수정할 재고] >> ");
												int upStock = sc.nextInt();
												System.out.println("-----------------------------------");
												dto.setpStock(upStock);
												System.out.println("[{" + dto.getpName() + "} 의 재고가 " + dto.getpStock()
														+ "개로 변경되었습니다]");
												System.out.println("-----------------------------------");
												break;
											} catch (InputMismatchException e) {
												System.out.println("-----------------------------------");
												System.out.println("[숫자로 입력해주십시오]");
												sc.nextLine();
											}
										}

									} else if (selectU == 3) {
										System.out.println(
												"[{" + dto.getpName() + "} 의 현재 이름 : {" + dto.getpName() + "} ]");
										System.out.print("[수정할 이름] >> ");
										String upName = sc.next();
										System.out.println("-----------------------------------");
										dto.setpName(upName);
										System.out.println("[상품의 이름이 {" + dto.getpName() + "} 으로 변경되었습니다]");
										System.out.println("-----------------------------------");

									} else if (selectU == 4) {
										while (true) {
											try {
												System.out.println("[{" + dto.getpName() + "} 의 현재 안전재고 : "
														+ dto.getSafetyStock() + "개]");
												System.out.print("[수정할 안전재고] >> ");
												int upsStock = sc.nextInt();
												System.out.println("-----------------------------------");
												dto.setSafetyStock(upsStock);
												System.out.println("[{" + dto.getpName() + "} 의 안전재고가 "
														+ dto.getSafetyStock() + "개로 변경되었습니다]");
												System.out.println("-----------------------------------");
												break;
											} catch (InputMismatchException e) {
												System.out.println("-----------------------------------");
												System.out.println("[숫자로 입력해주십시오]");
												sc.nextLine();
											}
										}

									} else if (selectU == 5) {
										System.out.println(
												"[{" + dto.getpName() + "} 의 현재 종류 : {" + dto.getpCategory() + "} ]");
										System.out.print("[수정할 종류] >> ");
										String upCate = sc.next();
										System.out.println("-----------------------------------");
										dto.setpCategory(upCate);
										System.out.println("[상품의 종류가 {" + dto.getpCategory() + "} 으로 변경되었습니다]");
										System.out.println("-----------------------------------");
									} else if (selectU == 6) {
										System.out.println("-----------------------------------");
										System.out.println("[이전 메뉴로 돌아갑니다]");
										break;
									} else {
										System.out.println("-----------------------------------");
										System.out.println("[선택지 중에 골라주십시오]");
									}
								} catch (InputMismatchException e) {
									System.out.println("-----------------------------------");
									System.out.println("[숫자로 입력해주십시오]");
									sc.nextLine();
								}
							}
							break;
						}
					}
					if (find = false) {
						System.out.println("-----------------------------------");
						System.out.println("[존재하지 않는 상품입니다]");
					}
				} else if (selectN == 2) {
					dashboard();
				} else if (selectN == 3) {
					System.out.println("-----------------------------------");
					System.out.println("[메뉴로 돌아갑니다]");
					break;
				}
			} catch (InputMismatchException e) {
				System.out.println("-----------------------------------");
				System.out.println("[숫자로 입력해주십시오]");
				sc.nextLine();
			}
		}
	}

	@Override
	public void pAdd() {
		while (true) {
			try {
				System.out.println("============[ 품목 추가 ]=============");
				System.out.println("1. 추가 품목 입력");
				System.out.println("2. 상품 목록 요약");
				System.out.println("3. 메뉴로 돌아가기");
				System.out.println("===================================");
				System.out.print("입력 >> ");

				int selectA = sc.nextInt();
				System.out.println("-----------------------------------");

				if (selectA == 1) {
					String namePr;
					String catePr;

					System.out.print("[상품 이름] : ");
					namePr = sc.next();
					if (checkName(namePr) == false) {
						System.out.print("[상품 종류] : ");
						catePr = sc.next();

						products.add(new ProductDto(namePr, catePr));
						System.out.println("-----------------------------------");
						System.out.println("[" + namePr + "  품목이 추가되었습니다]");
					} else {
						System.out.println("-----------------------------------");
						System.out.println("[이미 존재하는 상품입니다]");
					}
				} else if (selectA == 2) {
					dashboard();
				} else if (selectA == 3) {
					System.out.println("-----------------------------------");
					System.out.println("[메뉴로 돌아갑니다]");
					break;
				} else {
					System.out.println("-----------------------------------");
					System.out.println("[선택지 중에 골라주십시오]");
				}
			} catch (InputMismatchException e) {
				System.out.println("-----------------------------------");
				System.out.println("[숫자로 입력해주십시오]");
				sc.nextLine();
			}
		}

	}

	@Override
	public void pDelete() {
		while (true) {
			try {
				System.out.println("============[ 품목 삭제 ]=============");
				System.out.println("1. 제거 품목 입력");
				System.out.println("2. 상품 목록 요약");
				System.out.println("3. 메뉴로 돌아가기");
				System.out.println("===================================");
				System.out.print("입력 >> ");

				int selectD = sc.nextInt();
				System.out.println("-----------------------------------");

				if (selectD == 1) {
					boolean find = false;
					System.out.print("[상품 이름] : ");
					String namePr = sc.next();
					for (ProductDto dto : products) {
						if (dto.getpName().equals(namePr)) {
							find = true;
							products.remove(dto);
							System.out.println("-----------------------------------");
							System.out.println("[" + namePr + "  품목이 삭제되었습니다]");
							break;
						}
					}
					if (find == false) {
						System.out.println("-----------------------------------");
						System.out.println("[존재하지 않는 상품입니다]");
					}

				} else if (selectD == 2) {
					dashboard();
				} else if (selectD == 3) {
					System.out.println("-----------------------------------");
					System.out.println("[메뉴로 돌아갑니다]");
					break;
				} else {
					System.out.println("-----------------------------------");
					System.out.println("[선택지 중에 골라주십시오]");
				}
			} catch (InputMismatchException e) {
				System.out.println("-----------------------------------");
				System.out.println("[숫자로 입력해주십시오]");
				sc.nextLine();
			}
		}

	}
	
	public void fileSave() {
		fl.save();
	}
	public void fileLoad() {
		fl.load();
	}

	/////////////////////////////////////////////////////////////////

	public void dashboard() {
		int total = 0;
		int number = 1;
		int count = 0;
		for (ProductDto dto : products) {
			total = total + (dto.getpPrice() * dto.getpStock());
		}

		System.out.println("============[ 재고 요약 ]=============");
		System.out.println("총 상품 종류 : " + products.size());
		System.out.println("총 재고 자산 가치 : " + total + "원");
		for (ProductDto dto : products) {
			if (dto.getpStock() < dto.getSafetyStock()) {
				count++;
			}
		}
		if (count == 1) {
			for (ProductDto dto : products) {
				if (dto.getpStock() < dto.getSafetyStock()) {
					System.out.println("[품절 임박 경고] : '" + dto.getpName() + "'");
					break;
				}
			}
		} else if (count > 1) {
			for (ProductDto dto : products) {
				if (dto.getpStock() < dto.getSafetyStock()) {
					System.out.println("[품절 임박 경고] : '" + dto.getpName() + "' 외 " + (count - 1) + "건");
					break;
				}
			}
		}

		System.out.println("-----------------------------------");
		for (ProductDto dto : products) {
			System.out.print(number + ". ");
			System.out.print(dto.getpName() + "  | 가격 : ");
			System.out.print(dto.getpPrice() + "원  | 재고 : ");
			System.out.print(dto.getpStock() + "개");
			if (dto.getpStock() < dto.getSafetyStock()) {
				System.out.println("  (안전 재고 : " + dto.getSafetyStock() + "개) (경고!)");
			} else {
				System.out.println("  (안전 재고 : " + dto.getSafetyStock() + "개)");
			}
			number++;
		}

	}

	private void printInfo(ProductDto dto) {
		System.out.println("[상품 이름] > [" + dto.getpName() + "]");
		System.out.println("[상품 가격] > " + dto.getpPrice() + "원");
		System.out.println("[현재 재고] > " + dto.getpStock() + "개");
		System.out.println("[안전 재고] > " + dto.getSafetyStock() + "개");
		System.out.println("[상품 종류] > (" + dto.getpCategory() + ")");
	}

	public boolean checkName(String name) {
		boolean find = false;
		for (ProductDto dto : products) {
			if (dto.getpName().equals(name)) {
				find = true;
			}
		}
		return find;
	}

	public void discountPr() {
		System.out.print("[판매 상품] >> ");
		String sellPr = sc.next();
		boolean find = false;
		for (ProductDto dto : products) {
			if (dto.getpName().equals(sellPr)) {
				while (true) {
					find = true;
					if (dto.getpStock() > 0) {
						try {
							System.out.println("-----------------------------------");
							System.out.println("[" + dto.getpName() + " 의 남은 재고는 " + dto.getpStock() + "개 입니다]");
							System.out.println("[취소하시려면 0 을 입력해주십시오]");
							System.out.println("-----------------------------------");
							System.out.print("[판매 수량] >> ");
							int sellQu = sc.nextInt();
							if (dto.getpStock() >= sellQu && sellQu > 0) {
								dto.setpStock(dto.getpStock() - sellQu);
								System.out.println("[" + dto.getpName() + " 의 재고가 " + dto.getpStock() + "개 남았습니다]");
								if (dto.getpStock() < dto.getSafetyStock()) {
									System.out.println("(재고가 " + dto.getSafetyStock() + "개 미만입니다!)");
								}
								break;
							} else if (sellQu == 0) {
								System.out.println("-----------------------------------");
								System.out.println("[이전으로 돌아갑니다]");
								break;
							} else if (sellQu < 0) {
								System.out.println("-----------------------------------");
								System.out.println("[양수로 입력해주십시오]");
							} else {
								System.out.println("[재고가 부족합니다]");
								System.out.println("-----------------------------------");
							}
						} catch (InputMismatchException e) {
							System.out.println("-----------------------------------");
							System.out.println("[숫자로 입력해주십시오]");
							sc.nextLine();
						}
					} else {
						System.out.println("-----------------------------------");
						System.out.println("[입력하신 상품의 재고가 없습니다]");
					}
				}
			}

		}
		if (find == false) {
			System.out.println("-----------------------------------");
			System.out.println("[존재하지 않는 상품입니다]");
		}
	}

	public void countPr() {
		System.out.print("[주문 상품] >> ");
		String orderPr = sc.next();
		boolean find = false;
		for (ProductDto dto : products) {
			if (dto.getpName().equals(orderPr)) {
				while (true) {
					find = true;
					try {
						System.out.println("-----------------------------------");
						System.out.println("[" + dto.getpName() + " 의 재고가 " + dto.getpStock() + "개 있습니다]");
						System.out.println("[취소하시려면 0 을 입력해주십시오]");
						System.out.println("-----------------------------------");
						System.out.print("[주문 수량] >> ");
						int orderQu = sc.nextInt();
						if (orderQu == 0) {
							System.out.println("-----------------------------------");
							System.out.println("[이전으로 돌아갑니다]");
							break;
						} else if (orderQu < 0) {
							System.out.println("-----------------------------------");
							System.out.println("[양수로 입력해주십시오]");
						} else {
							System.out.println("-----------------------------------");
							dto.setpStock(dto.getpStock() + orderQu);
							System.out.println("[" + dto.getpName() + " 의 재고가 " + orderQu + "개 추가되었습니다]");
							System.out.println("[" + dto.getpName() + " 의 재고가 " + dto.getpStock() + "개 남았습니다]");
							break;
						}

					} catch (InputMismatchException e) {
						System.out.println("-----------------------------------");
						System.out.println("[숫자로 입력해주십시오]");
						sc.nextLine();
					}
				}
			}

		}
		if (find == false) {
			System.out.println("-----------------------------------");
			System.out.println("[존재하지 않는 상품입니다]");
		}
	}

	public void dummyData() {
		int number = (int) (Math.random() * 4) + 3;
		String[] name = { "우유", "라면", "치즈", "소시지", "요거트", "참치캔" };
		String[] cate = { "유제품", "가공식품", "유제품", "가공식품", "유제품", "가공식품" };

		for (int i = 0; i < number; i++) {
			int price = ((int) (Math.random() * 8) + 2) * 500;
			int stock = (int) (Math.random() * 11) + 5;
			int sStock = (int) (Math.random() * 11) + 5;

			products.add(new ProductDto(name[i], price, stock, sStock, cate[i]));

		}

	}

}
