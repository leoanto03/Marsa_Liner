<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.finance.transaction">Transaction</a></li>
				<li><a x-ui-sref="app.finance.transaction.pendingBL">Pending
						BL</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="pendingblListForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Company</label>
								<div class="col-md-7">
									<!-- 	<selectivity list="companylist" property="company" name="company"
										object="pendingblList.company"></selectivity> -->
									<select id="txtcompany" multiple="multiple" name="company"
										ng-model="pendingblList.company"
										ng-options="option.companyCode as option.companyName for option in companylist">
										<!-- <option data-ng-repeat="option in companylist"
											value="{{getCompanyOptionId(option)}}"
											ng-selected="isCompanyOptionSelected(option)"
											data-ng-bind-template="{{option.companyName}}"></option> -->
									</select>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<!--  	<selectivity list="polList"
										property="pendingblList.pol" name="pol"
										></selectivity> -->
									<select id="txtPol" multiple="multiple" name="pol"
										ng-model="pendingblList.pol"
										ng-options="option.text for option in polList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in polList"
											value="{{getPolOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.text}}"></option>
									</select>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-5">From
									Date </label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="bl_fromDate">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="pendingblList.fromDate"
											name="fromDate" id="fromDate"> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<!-- 	<selectivity list="vesselList" property="vessel" name="vessel"
										object="pendingblList.vessel"></selectivity> -->
									<select id="txtvessel" multiple="multiple" name="vessel"
										ng-model="pendingblList.vessel"
										ng-options="option.vesselName for option in vesselList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in vesselList"
											value="{{getVesseleOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.vesselName}}"></option>
									</select>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									<!-- <selectivity list="podList"
										property="pendingblList.pod" name="pod"
										></selectivity> -->
									<select id="txtPod" multiple="multiple" name="pod"
										ng-model="pendingblList.pod"
										ng-options="option.text for option in podList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in podList"
											value="{{getPodOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.text}}"></option>
									</select>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-5">To
									Date </label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="bl_toDate">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="pendingblList.toDate"
											name="toDate" id="toDate"> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					
						
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<!-- <selectivity list="voyageList"
										property="pendingblList.voyage" name="voyage"
										object="voyage"></selectivity> -->
									<select id="txtVoyage" multiple="multiple" name="voyage"
										ng-model="pendingblList.voyage"
										ng-options="option.text for option in voyageList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in voyageList"
											value="{{getVoyageOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.text}}"></option>
									</select>
								</div>

							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Slot A/c</label>
								<div class="col-md-7">
									<!-- <selectivity list="slotList" property="pendingblList.slot" name="slot"	></selectivity> -->
									<select id="txtSlot" multiple="multiple" name="slot"
										ng-model="pendingblList.slotCode"
										ng-options="option.mloShortName for option in slotList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in slotList"
											value="{{getSlotOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.mloShortName}}"></option>
									</select>

								</div>
							</div>
							
								<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Bl No</label>
							<div class="col-md-7"> 
							
							     <div id="blno" class="selectivity-input example-input selectivity-slot blno" ><input type="text" class="input-sm selectivity-single-select-input" ng-model="pendingblList.blno" ng-model="pendingblList.blno" nextvalue="blno"></div>  
							
 							</div> 
						</div> 
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group ">
								<label class="col-md-5 control-label"> Service </label>
								<div class="col-md-7">
									<select id="txtservice" multiple="multiple" name="service"
										ng-model="pendingblList.service"
										ng-options="option.service_name for option in serviceList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in serviceList"
											value="{{getServiceOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.service_name}}"></option>
									</select>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				
				<div style="font-size: 14px; padding: 0; color: red;">
				<br>
			<span> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Note :- Please click on "Search" button for Department Update on pending to be Invoiced rows
				
			</span><br> 
		</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">

							<security:authorize access="hasRole('${form_code}_${unlock}')">

								<button class="btn btn-success btn-m" type="button"
									tooltip="SEARCH" ng-click="Search(pendingblList)">
									<i class="fa">Search</i>
								</button>

							</security:authorize>

							<security:authorize access="hasRole('${form_code}_${add}')">
								<button class="btn btn-success btn-m" type="button"
									tooltip="SUBMIT" ng-click="Submit(pendingblList)">
									<i class="fa">Submit</i>
								</button>
							</security:authorize>
							
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button id="exportXl" class="btn btn-primary"
									data-ng-click="ExportPendingBl(pendingblList)" type="button" ng-disabled="isPendingBlExporting">
									<i class="fa fa-print"></i> Export
								</button>
								
								<button id="exportPlXl" class="btn btn-success"
									data-ng-click="ExportTobeInvoice(pendingblList)" type="button" ng-disabled="isExportTobeInvoice">
									<i class="fa fa-print"></i>Pending to be Invoiced
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${add}')">
								<a id="tbExcelExport" style="display: none"
									ng-href={{pendingblList.filePath}}
									download={{pendingblList.fileName}}></a>

								<!-- <button id="exportPlXl" class="btn btn-success"
									data-ng-click="ExportTobeInvoice(pendingblList)" type="button" ng-disabled="isExportTobeInvoice">
									<i class="fa fa-print"></i>Pending to be Invoiced
								</button> -->
								<a id="tbExcelPlExport" style="display: none"
									ng-href={{pendingblList.filePath}}
									download={{pendingblList.fileName}}></a>

								<button ng-if="userId=='M001'" id="exportPendingSchXl" class="btn btn-danger"
									data-ng-click="trgPendingScheduler()" type="button">
									<i class="fa fa-bolt"></i>Trigger Pending Scheduler
								</button>
								<a id="tbExcelPHCExport" style="display: none"
									ng-href={{pendingblList.filePath}}
									download={{pendingblList.fileName}}></a>
							</security:authorize>
							<button class="btn btn-info" type="reset" id="reset"
								data-ng-click="resetAll(pendingblList)">
								<i class="fa fa-undo"></i> Reset
							</button>
						</div>
					</div>
				</div>
			</form>
				<!-- ===== Embedded Invoice Reason Check (reuses invoiceReasonCheck/* endpoints) ===== -->
				<div class="panel panel-default" style="margin-top:10px;">
					<div class="panel-heading font-bold" style="cursor:pointer; color:#ffffff;" ng-click="toggleReasonPanel()">
						<i class="fa" ng-class="showReasonPanel ? 'fa-chevron-down' : 'fa-chevron-right'"></i>
						Get Invoice Reason
					</div>
					<div class="panel-body" ng-show="showReasonPanel">
						<form class="form-horizontal" name="pendingReasonForm" novalidate>
							<div class="row book-widget-row">
								<div class="col-sm-12 col-md-6">
									<fieldset>
										<div class="form-group form-group-label-left">
											<label class="col-md-4 col-md-offset-1 control-label">BL No.</label>
											<div class="col-md-6">
												<selectivity list="reasonBlList" property="reasonData.blNo" id="rc_bl_no"></selectivity>
											</div>
										</div>
										<div class="form-group form-group-label-left">
											<label class="col-md-4 col-md-offset-1 control-label">Quotation No.</label>
											<div class="col-md-6">
												<selectivity list="reasonQuotationList" property="reasonData.quotationNo" id="rc_quotation_no"></selectivity>
											</div>
										</div>
									</fieldset>
								</div>
							</div>
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-click="findReasonPbl()">Get Reason</button>
										<button class="btn btn-info" type="button" ng-click="resetReason()"><i class="fa fa-undo"></i> Reset</button>
									</div>
								</div>
							</div>
							<div ng-show="reasonResult">
								<div class="row">
									<div class="col-md-6">
										<div class="panel panel-default">
											<div class="panel-heading font-bold" style="color:#ffffff;">Bill of Lading / Loading</div>
											<table class="table table-bordered table-striped">
												<tr><td>BL No.</td><td ng-bind="reasonResult.blNo"></td></tr>
												<tr><td>Vessel</td><td ng-bind="reasonResult.vessel"></td></tr>
												<tr><td>Voyage</td><td ng-bind="reasonResult.voyage"></td></tr>
												<tr><td>Sector</td><td ng-bind="reasonResult.sector"></td></tr>
												<tr><td>POL (ISO)</td><td>{{reasonResult.pol}} <span ng-show="reasonResult.polIso">({{reasonResult.polIso}})</span></td></tr>
												<tr><td>POD (ISO)</td><td>{{reasonResult.pod}} <span ng-show="reasonResult.podIso">({{reasonResult.podIso}})</span></td></tr>
												<tr><td>FPOD (ISO)</td><td>{{reasonResult.fpod}} <span ng-show="reasonResult.fpodIso">({{reasonResult.fpodIso}})</span></td></tr>
												<tr><td>Customer</td><td ng-bind="reasonResult.customer"></td></tr>
												<tr><td>Slot</td><td ng-bind="reasonResult.slot"></td></tr>
												<tr><td>Sub-slot</td><td ng-bind="reasonResult.subSlot"></td></tr>
												<tr><td>Stack</td><td ng-bind="reasonResult.stack"></td></tr>
												<tr><td>Billing Terms</td><td ng-bind="reasonResult.billingTerms"></td></tr>
												<tr><td>Special Terms</td><td ng-bind="reasonResult.specialTerms"></td></tr>
												<tr><td>Sailing Date</td><td ng-bind="reasonResult.sailingDate"></td></tr>
											</table>
										</div>
									</div>
									<div class="col-md-6">
										<div class="panel panel-default">
											<div class="panel-heading font-bold" style="color:#ffffff;">Quotation</div>
											<table class="table table-bordered table-striped">
												<tr><td>Quotation No.</td><td ng-bind="reasonResult.quotationNo"></td></tr>
												<tr><td>Quotation Type</td><td ng-bind="reasonResult.quoteType"></td></tr>
												<tr><td>Quote POL (ISO)</td><td>{{reasonResult.quotePol}} <span ng-show="reasonResult.quotePolIso">({{reasonResult.quotePolIso}})</span></td></tr>
												<tr><td>Quote POD (ISO)</td><td>{{reasonResult.quotePod}} <span ng-show="reasonResult.quotePodIso">({{reasonResult.quotePodIso}})</span></td></tr>
												<tr><td>Quote POT (ISO)</td><td>{{reasonResult.quotePot}} <span ng-show="reasonResult.quotePotIso">({{reasonResult.quotePotIso}})</span></td></tr>
												<tr><td>Container Type</td><td ng-bind="reasonResult.quoteContainerType"></td></tr>
												<tr><td>Terms of Shipment</td><td ng-bind="reasonResult.quoteTerms"></td></tr>
												<tr><td>Validity</td><td>{{reasonResult.validFrom}} <span ng-show="reasonResult.validTill">- {{reasonResult.validTill}}</span></td></tr>
												<tr><td>Payer</td><td ng-bind="reasonResult.quotePayer"></td></tr>
											</table>
										</div>
									</div>
								</div>
								<div class="row">
									<div class="col-md-12">
										<div class="alert" ng-class="{'alert-success': reasonResult.matched, 'alert-danger': !reasonResult.matched}">
											<strong ng-show="!reasonResult.matched">Not invoiced &mdash; reason</strong>
											<strong ng-show="reasonResult.matched">Eligible for invoicing</strong>
											<span ng-show="reasonResult.department"> ({{reasonResult.department}})</span>
											<p ng-bind="reasonResult.reason" style="white-space: pre-line;"></p>
										</div>
									</div>
								</div>
							</div>
						</form>
					</div>
				</div>

		</div>








		<div class="row">
			<div class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
				<div class="widget-body no-padding ">

					<div class="table-responsive ">
						<div id="LoadingSummaryDetails">
							<scrollable-table watch="globalLoadingSummaryDetails">
							<table border=1 cellspacing=0 cellpadding=0 bordercolor="#808080"
								class="table table-striped table-bordered table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>


										<th class="width_7 text-center"
											data-ng-repeat="column in flsPendingBlMessageList "
											data-ng-class={hide:(!column.visible)}
											rowspan={{column.rowspan}} colspan={{column.colspan}}>{{column.title}}</th>




									</tr>


								</thead>

								<tbody id="viewLoadingSummary">






								</tbody>
							</table>
							</scrollable-table>
						</div>


					</div>
				</div>
				<div class="row" style="text-align: center"
					ng-if="flsPendingBlMessageList.length>0">
					<button class="btn btn-success btn-m" type="button"
						tooltip="UPDATE" ng-click="updatePendingBl()">
						<i class="fa">Update</i>
					</button>
				</div>
			</div>

		</div>








	</div>
</div>
