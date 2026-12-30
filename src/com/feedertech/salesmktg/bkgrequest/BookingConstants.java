package com.feedertech.salesmktg.bkgrequest;


public class BookingConstants {
	
	public enum Special {ANIMAL_FEED("ANIMAL FEED"),ACCOMODATION("Accomodation"),BREAKBULK("BREAKBULK"),CAR("CAR"),Correction_Adv("Correction Adv.")
		,DAMAGED_UNIT("DAMAGED UNIT"),Diff_Ex_Vsls("Diff Ex.Vsls"),Direct("Direct"),FLEXI_GENERAL("FLEXI GENERAL"),GWADAR("GWADAR"),HELIUM_TANKS("HELIUM TANKS")
		,IMCO_IG("IMCO+IG"),INDIRECT("Indirect"),JV_TBL("JV TBL"),LOCAL("LOCAL"),LPG_TANKS("LPG TANKS"),MESSAID_CARGO("MESSAID CARGO"),MIXED_IMCO("MIXED IMCO")
		,MUNTAJAT("MUNTAJAT CARGO / Q TERMINAL"), Multi_Agent("Multi Agent"), NIL_SLOTLOSS("Nil Slot Loss"),OOG_SPECIAL("OOG SPECIAL"), OT("OT/FR IG")
		,OVERWEIGHT_UNITS("OVERWEIGHT UNITS"),One_off_Rate("One-Off Rate"), PALLET_WIDE("PALLET WIDE"), QATALUM_CARGO("QATALUM CARGO"),PRMOC("PRMOC"),REEFER_OOG("REEFER+OOG"),RFDRY("RFDRY")
		,ROB("ROB"), Special_rate("SPECIAL RATE"),SPECIAL_RATE("SPECIAL RATE"),STACK_USAGE("Stack Usage"),TS("T/S"),TZHAZ("T/S HAZ")
		,TSREEFER("T/S REEFER"),REEFER_SPECIAL_RATE("REEFER SPECIAL RATE"), TANK_SURCHARGE("TANK SURCHARGE"),VESSEL_SKIPPING("VESSEL SKIPPING"),WET_BLUE_SHIPMENTS("WET BLUE SHIPMENTS"),
		TS_ON_CUSTOMER_ACCOUNT_AND_TS_CARGO("T/S ON CUSTOMER ACCOUNT AND T/S CARGO"),TS_ON_CUSTOMER_ACCOUNT_AND_LOCAL_CARGO("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO"),TS_ON_CUSTOMER_ACCOUNT_AND_TS_HAZ_CARGO("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO"),
		TS_ON_CUSTOMER_ACCOUNT_AND_LOCAL_HAZ_CARGO("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO"),TS_ON_CUSTOMER_ACCOUNT_AND_TS_REEFER_CARGO("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO"),
		TS_ON_CUSTOMER_ACCOUNT_AND_LOCAL_REEFER_CARGO("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO"),TS_ON_CUSTOMER_ACCOUNT_AND_TS_FLEXI_GENERAL("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL"),
		TS_ON_CUSTOMER_ACCOUNT_AND_FLEXI_GENERAL("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"),ENTRY_AND_EXIT_SURCHARGE("ENTRY AND EXIT SURCHARGE"),BITUTAINER("BITUTAINER"),BOROUGE("BOROUGE"),
		TS_REEFER_AND_IMCO("T/S REEFER AND IMCO"),AGENCY_COMM_FOR_TS("AGENCY COMM FOR T/S"),BUNDLE("BUNDLE"),LUMPSUM("LUMPSUM"),IKEA_BIZ("IKEA BIZ");
		
//		, IMOOG20("IMOOG20"), IMOOG40("IMOOG40"), 
//				,IMCO_OOG("IMCO+OOG")
		
//		REEFER_BAF("REEFER BAF") removed reefer baf on 25/02/2020 
		private String displayName;

		private Special(String displayName) {
			this.displayName = displayName;
		}

		public String displayName() {
			return displayName;
		}

		public static String getEnumByString(String code) {
			for (Special e : Special.values()) {
				if (code.equals(e.displayName()))
					return e.name();
			}
			return null;
		}
	}
	public enum BillingTerms {
		 DF("DF"), Direct_rates("Direct rates"),FLEXI_GENERAL("FLEXI GENERAL"),GWADAR("GWADAR"),JV_TBL("JV TBL"),MUNTAJAT("MUNTAJAT"), 
		 Not_to_be_Invoiced("Not to be Invoiced"),One_off_Rate("One-Off Rate"), Special_rate("SPECIAL RATE"),SWAP("SWAP"),TS("T/S"),
		 VESSEL_SKIPPING("VESSEL SKIPPING"),WET_BLUE_SHIPMENTS("WET BLUE SHIPMENTS"),T_S_ON_CUSTOMER_ACCOUNT("T/S ON CUSTOMER ACCOUNT"),TANK_SURCHARGE("TANK SURCHARGE"),ENTRY_AND_EXIT_SURCHARGE("ENTRY AND EXIT SURCHARGE"),Diff_Ex_Vsls("Diff Ex.Vsls");

		private String displayName;

		private BillingTerms(String displayName) {
			this.displayName = displayName;
		}

		public String displayName() {
			return displayName;
		}

		public static String getEnumByString(String code) {
			for (BillingTerms e : BillingTerms.values()) {
				if (code.equals(e.displayName()))
					return e.name();
			}
			return null;
		}
	}

	public enum Imcharge {
		DIRECT("DIRECT"), IN_DIRECT("IN-DIRECT");

		String displayName;

		private Imcharge(String displayName) {
			this.displayName = displayName;
		}

		public String displayName() {
			return displayName;
		}
	}

	public enum Shipment {
		FIFO("FIFO"),FI_FO("FI/FO"), CY_FO("CY/FO"), FI_CY("FI/CY"), FI_HK("FI/HK"), HK_FO("HK/FO"), HK_CY("HK/CY"), CY_HK("CY/HK"), CY_CY("CY/CY"), FI_TK("FI/TK"), TK_FO(
				"TK/FO"),CYTK("CY/TK"),TKCY("TK/CY");

		private String displayName;

		private Shipment(String displayName) {
			this.displayName = displayName;
		}

		public String displayName() {
			return displayName;
		}

		public static String getEnumByString(String code) {
			for (Shipment e : Shipment.values()) {
				if (code.equals(e.displayName()))
					return e.name();
			}
			return null;
		}
	}

	public enum Duplicatevalidation {
		VERESK_STACK("veresk"), SSF_SLOT("marsa"), CYFO_SHIPMENT("cy/fo"), HAP("HAP"), HAPAGDXB("HAPAGDXB"), ERROR_MESSAGE(
				" - Same Values repeated for the columns Customer, POL, POD, FPOD, Stack, Slot, SubSlot, Invoice To, Shipment, Special,Billing Terms."), DUPLICATE_MESSAGE(
				" Already Booking Exist for the above customer with same data.");
		private String displayName;

		private Duplicatevalidation(String displayName) {
			this.displayName = displayName;
		}

		public String displayName() {
			return displayName;
		}
	}
	
	public final static String OPERATION_LABEL="OPERATION";
	public final static String CSR_LABEL="CUSTOMER SERVICE";
	public final static String PRCING_LABEL="PRICING";
	public final static String TRADE_LABEL="TRADE";
	public final static String TENDER_LABEL="TENDER";
	public final static String REDSEA_LABEL="RED SEA";
	public final static String S_M_LABEL="Sales n Mktg";
	public final static String PRCING_CO_LABEL="PRICING C/O SALES";
	public final static String SINGAPORE_TEAM_LABEL="SINGAPORE TEAM";
	public final static String FINANCE_LABEL="Finance";
	
	public final static String OPERATION_KEY="DP002";
	public final static String CSR_KEY="DP003";
	public final static String PRCING_KEY="DP013";
	public final static String TRADE_KEY="DP015";
	public final static String TENDER_KEY="DP022";
	public final static String REDSEA_KEY="DP023";
	public final static String PRCING_CO_KEY="DP024";
	public final static String SINGAPORE_TEAM="DP025";
	public final static String FINANCE_KEY="DP011";
	
	public final static String SIN_LABEL="SIN";
}
