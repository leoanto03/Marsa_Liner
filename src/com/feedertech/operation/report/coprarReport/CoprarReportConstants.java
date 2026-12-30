package com.feedertech.operation.report.coprarReport;


public class CoprarReportConstants {
	
	public enum Special {
		Correction_Adv("Correction Adv."), Diff_Ex_Vsls("Diff Ex.Vsls"), IMOOG20("IMOOG20"), IMOOG40("IMOOG40"), Multi_Agent("Multi Agent"), 
		 One_off_Rate("One-Off Rate"), Special_rate("SPECIAL RATE"), SWAP("SWAP"), OT("OT/FR IG"), ACCOMODATION(
				"Accomodation"), NIL_SLOTLOSS("Nil Slot Loss"),STACK_USAGE("Stack Usage"),INDIRECT("Indirect"),ROB("ROB"),Direct("Direct"),PRMOC("PRMOC"),RFDRY("RFDRY")
				,BREAKBULK("BREAKBULK"),TS("T/S"),LOCAL("LOCAL"),MUNTAJAT("MUNTAJAT CARGO / Q TERMINAL"),VESSEL_SKIPPING("VESSEL SKIPPING"),SPECIAL_RATE("SPECIAL RATE"),
				OVERWEIGHT_UNITS("OVERWEIGHT UNITS"),LPG_TANKS("LPG TANKS"),HELIUM_TANKS("HELIUM TANKS"),CAR("CAR"),FLEXI_GENERAL("FLEXI GENERAL"),ANIMAL_FEED("ANIMAL FEED"),MESSAID_CARGO("MESSAID CARGO"),
				TZHAZ("T/S HAZ"),JV_TBL("JV TBL"),IMCO_OOG("IMCO+OOG"),IMCO_IG("IMCO+IG"),TSREEFER("T/S REEFER"),DAMAGED_UNIT("DAMAGED UNIT"),OOG_SPECIAL("OOG SPECIAL"),GWADAR("GWADAR"),
				WET_BLUE_SHIPMENTS("WET BLUE SHIPMENTS"),MIXED_IMCO("MIXED IMCO"),REEFER_OOG("REEFER+OOG"),REEFER_SPECIAL_RATE("REEFER SPECIAL RATE"),TANK_SURCHARGE("TANK SURCHARGE"),PALLET_WIDE("PALLET WIDE"),QATALUM_CARGO("QATALUM CARGO"),
				TS_ON_CUSTOMER_ACCOUNT_AND_TS_CARGO("T/S ON CUSTOMER ACCOUNT AND T/S CARGO"),TS_ON_CUSTOMER_ACCOUNT_AND_LOCAL_CARGO("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO"),TS_ON_CUSTOMER_ACCOUNT_AND_TS_HAZ_CARGO("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO"),
				TS_ON_CUSTOMER_ACCOUNT_AND_LOCAL_HAZ_CARGO("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO"),TS_ON_CUSTOMER_ACCOUNT_AND_TS_REEFER_CARGO("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO"),
				TS_ON_CUSTOMER_ACCOUNT_AND_LOCAL_REEFER_CARGO("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO"),TS_ON_CUSTOMER_ACCOUNT_AND_TS_FLEXI_GENERAL("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL"),TS_ON_CUSTOMER_ACCOUNT_AND_FLEXI_GENERAL("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"),
				ENTRY_AND_EXIT_SURCHARGE("ENTRY AND EXIT SURCHARGE"),BITUTAINER("BITUTAINER"),BOROUGE("BOROUGE"),TS_REEFER_AND_IMCO("T/S REEFER AND IMCO"),AGENCY_COMM_FOR_TS("AGENCY COMM FOR T/S"),BUNDLE("BUNDLE"),LUMPSUM("LUMPSUM"),IKEA_BIZ("IKEA BIZ");
		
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
		 DF("DF"),SWAP("SWAP"), Not_to_be_Invoiced(
					"Not to be Invoiced"), Direct_rates(
							"Direct rates"),One_off_Rate("One-Off Rate"),VESSEL_SKIPPING("VESSEL SKIPPING"), Special_rate("SPECIAL RATE"),GWADAR("GWADAR"),WET_BLUE_SHIPMENTS("WET BLUE SHIPMENTS"),MUNTAJAT("MUNTAJAT"), FLEXI_GENERAL("FLEXI GENERAL"),JV_TBL("JV TBL"),TS("T/S"),T_S_ON_CUSTOMER_ACCOUNT("T/S ON CUSTOMER ACCOUNT"),TANK_SURCHARGE("TANK SURCHARGE"),ENTRY_AND_EXIT_SURCHARGE("ENTRY AND EXIT SURCHARGE"),Diff_Ex_Vsls("Diff Ex.Vsls");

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
		FIFO("FIFO"), CY_FO("CY/FO"), FI_CY("FI/CY"), FI_HK("FI/HK"), HK_FO("HK/FO"), HK_CY("HK/CY"), CY_HK("CY/HK"), CY_CY("CY/CY"), FI_TK("FI/TK"), TK_FO(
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
	
	public final static String OPERATION_KEY="DP002";
	public final static String CSR_KEY="DP003";
	public final static String PRCING_KEY="DP013";
	public final static String TRADE_KEY="DP015";
	
	public final static String SIN_LABEL="SIN";
}
