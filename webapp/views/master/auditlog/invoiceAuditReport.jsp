<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" novalidate
				name="InvoiceAuditReportform">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12" data-ng-hide="isHide">
						<div class="col-md-3 col-lg-3">
							<div class="form-group">
								<label class="col-md-4 control-label">FROM DATE</label>
								<div class="col-md-8">
									<ng-bs3-datepicker data-ng-model="InvoiceAuditReport.fromDate"
										name="fromDate" id="fromDate" />
									<label class="control-label text-left" id="4" 
										name="fromDate">{{InvoiceAuditReport.fromDate}}</label>
								</div>
							</div>
						</div>
						<div class="col-md-3 col-lg-3">
							<div class="form-group">
								<label class="col-md-4 control-label">TO DATE</label>
								<div class="col-md-8">
									<ng-bs3-datepicker data-ng-model="InvoiceAuditReport.toDate" 
										name="toDate" id="toDate" />
									<label class="control-label text-left" id="toDate" 
										name="toDate" data-ng-model="InvoiceAuditReport.toDate">{{InvoiceAuditReport.toDate}}</label>
								</div>
							</div>
						</div>
						<div class="col-md-3 col-lg-3">

							<div class="form-group">
								<label class="col-md-4 control-label">Vessel</label>

								<div class="col-md-8">
									<selectivity list="vesselList"
										property="InvoiceAuditReport.vessel" id="vessel"></selectivity>
								</div>
							</div>
						</div>
						<div class="col-md-3 col-lg-3">
							<div class="form-group">
								<label class="col-md-4 control-label">VOYAGE</label>
								<div class="col-md-8">
									<selectivity list="voyageList"
										property="InvoiceAuditReport.voyage" id="voyage"></selectivity>
								</div>
							</div>
						</div>
					</div>
			<%-- 		<div class="col-sm-12 col-md-12 col-lg-12" style="margin-left: 202px; margin-top: 31px" data-ng-hide="isHide">
						<div class="form-group">
							<security:authorize access="hasRole('${form_code}_${view}')">
								<button class="btn btn-success" type="submit"
									ng-click="view('rfnotbilled')">RF NOT BILLED</button>
							</security:authorize>
							<button type="reset" class="btn btn-success" tooltip="Reset"
								ng-click="view('rfexcessbilled')">RF EXCESS BILLED</button>

							<button class="btn btn-success" ng-click="view('imconotbilled');"
								type="button">IMCO NOT BILLED</button>

							<button class="btn btn-success"
								ng-click="view('imcoexcessbuild');" type="button">IMCO
								EXCESS BILLED</button>

							<button class="btn btn-success" ng-click="view('oogslnotbuild');"
								type="button">OOGSL NOT BILLED</button>

							<button class="btn btn-success" ng-click="view('rinotbuild');"
								type="button">RF NOT BUILD</button>
						</div>
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<button class="btn btn-success" type="submit"
									ng-click="view('referthcexcessbilled')">REFER THC
									EXCESS BILLED</button>
								<button class="btn btn-success"
									ng-click="view(referthcnotbilled');" type="button">
									REFER THC NOT BILLED</button>
								<button class="btn btn-success"
									ng-click="view('oogthcnotbilled');" type="button">OOG
									THC EXCESS BILLED</button>
								<button class="btn btn-success"
									ng-click="view('oogthcnotbilled');" type="button">OOG
									THC NOT BILLED</button>
								<button class="btn btn-success"
									ng-click="view('imcothcexcessbilled');" type="button">
									IMCO THC EXCESS BILLED</button>
							</div>
						</div>
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<button class="btn btn-success"
									ng-click="view('m1excessbilled')" type="button">M1
									EXCESS BILLED</button>
								<button class="btn btn-success" ng-click="view('m1notbilled');"
									type="button">M1 NOT BILLED</button>
								<button class="btn btn-success"
									ng-click="view('gearcharexcessbilled');" type="button">
									GEAR CHARGES EXCESS BILLED</button>
								<button class="btn btn-success"
									ng-click="view('gearchargesnotilled');" type="button">
									GEAR CHARGES NOT BILLED</button>
								<button class="btn btn-success"
									ng-click="view('imcothcnotbilled');" type="button">
									IMCO THC NOT BILLED</button>
							</div>
						</div>
					</div> --%>
					
					<div class="col-sm-12 col-md-12 col-lg-12" >
						<div class="container">
							<h2>Invoice Audit Report</h2>                                                                                    
							<div class="list-group">
							<a href="#/invoiceauditlog/invoiceViewPage/1/r1t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">Reefer Container is available in FLS but not Reefer Surcharge</a> 
								<!-- <a href="#/invoiceauditlog/invoiceViewPage/1/r1t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">Reefer Container is available in FLS but not Reefer Surcharge</a> -->
								<a href="#/invoiceauditlog/invoiceViewPage/0/r2t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">Reefer Surcharge in Invoice but No Reefer Container</a> 
								<a href="#/invoiceauditlog/invoiceViewPage/1/r3t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">OOG Container is available in FLS but no Slot Loss</a>
								<a href="#/invoiceauditlog/invoiceViewPage/0/r4t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">OOG Surcharge in Invoice but No OOG Container</a>
								<a href="#/invoiceauditlog/invoiceViewPage/1/r5t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">OOG Container is available in FLS but no OOG Surcharge</a>
								
								<a href="#/invoiceauditlog/invoiceViewPage/0/r6t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">IMCO Container is available in FLS but not IMCO Surcharge</a>
								<a href="#/invoiceauditlog/invoiceViewPage/1/r7v/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">IMCO Surcharge in Invoice but No IMCO Container</a>
								<a href="#/invoiceauditlog/invoiceViewPage/0/r8t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">MI</a>
								<a href="#/invoiceauditlog/invoiceViewPage/1/r9t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">Gear Charges in Invoice for all containers </a>
								<a href="#/invoiceauditlog/invoiceViewPage/1/r10t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">Gear Charges in Invoice  but not loaded </a>
								<a href="#/invoiceauditlog/invoiceViewPage/1/r11t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">Invoices for Gear Charges for other containers </a>
							 	
								<a href="#/invoiceauditlog/invoiceViewPage/0/r12t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">IMCO THC for all containers</a>
								<a href="#/invoiceauditlog/invoiceViewPage/0/r13t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">IMCO THC for invoiced but not loaded </a>
								<a href="#/invoiceauditlog/invoiceViewPage/0/r14t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">OTHER Containers invoices for IMCO THC</a> 
								<a href="#/invoiceauditlog/invoiceViewPage/1/r15t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">OOG THC for all containers</a>
								<a href="#/invoiceauditlog/invoiceViewPage/1/r16t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">OTHER containers invoices for OOG THC</a> 
								<a href="#/invoiceauditlog/invoiceViewPage/0/r17t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">REEFER THC for all containers</a>
								<a href="#/invoiceauditlog/invoiceViewPage/0/r18t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">REEFER THC in Invoice  but not loaded </a>
								<a href="#/invoiceauditlog/invoiceViewPage/0/r19t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">OTHER Containers invoices for REFER THC</a> 
								<a href="#/invoiceauditlog/invoiceViewPage/0/r20t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">REFER IMCO EXCESS BILLED</a> 
								<a href="#/invoiceauditlog/invoiceViewPage/0/r21t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">REFER IMCO LESS BILLED</a> 
								 <a href="#/invoiceauditlog/invoiceViewPage/0/r22t/{{InvoiceAuditReport.vessel}}/{{InvoiceAuditReport.voyage}}/{{InvoiceAuditReport.fromDate}}/{{InvoiceAuditReport.toDate}}" class="list-group-item">CONSOLIDATED VIEW</a> 
							</div>
						</div>
						
					</div>
				</div>
			</form>
		</div>
	</div>
</div>




