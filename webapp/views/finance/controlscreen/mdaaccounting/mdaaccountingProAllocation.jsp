<style>
.table td {
	padding: 3px !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="disbursementAccountForm"
				novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group" ng-if="isEdit=='true'" ng-hide="true">
								<label class="col-md-4 control-label"> Disbursement Code
									<span style="color: red;">*</span>
								</label> <label class="col-md-1 control-label">{{disbursementAccount.disbursemnetCode}}</label>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Agent <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<!-- 		         					<input type="text" placeholder="Search Supplier" ng-model="disbursementAccount.supplierCode" name="supplierCode"
                                          typeahead="c  as c.supplierName for c in supplierList | filter:$viewValue | limitTo:10" 
                                          typeahead-on-select='setCurrency($item, $model, $label)' 
                                          class="form-control input-sm" required >
                                           -->
									<selectivity list="supplierList" disabled="true"
										property="disbursementAccount.supplierCode"
										ng-model="disbursementAccount.supplierCode" id="supplierCode"
										name="supplierCode" object="tempDropDownObj" 
										validation="required" friendly-name="Supplier"
										form-name="disbursementAccountForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Disbursement Date
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-5 control-label">
									<ng-bs3-datepicker
										data-ng-model="disbursementAccount.disdisbursemnetDate"
										date-format="DD/MM/YYYY"
										form-name="disbursementAccountForm" friendly-name="Date"
										form-name="disbursementAccountForm" readonly
										data-ng-change="enableTaxComponent();"
										id="disdisbursemnetDate" />
								</div>
								<!-- <div class="col-md-5">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control"
											ng-model="disbursementAccount.disdisbursemnetDate"
											placeholder="dd/mm/yyyy" id="disdisbursemnetDate"
											name="disdisbursemnetDate" onchange="checkDate();"
											value="{{disbursementAccount.disdisbursemnetDate}}"
											friendly-name="Date" form-name="disbursementAccountForm" />
										<span class="input-group-addon"> <span
											class="glyphicon glyphicon-calendar"> </span>
										</span>
									</div>
								</div> -->
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Vessel <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="vesselList" disabled="true"
										property="disbursementAccount.vesselCode"
										ng-model="disbursementAccount.vesselCode" id="vesselCode"
										name="vesselCode" object="tempDropDownObj"
										validation="required" friendly-name="Vessel"
										form-name="disbursementAccountForm"></selectivity>
									<!--   <select ng-model="disbursementAccount.vesselCode"
                                   id="vessel_id"
                                   name="berthId"
                                   allow-single-deselect="true"
                                   chosen
                                   search_contains="true"     ng-change="getVoyage1(r)"                              
                                   ng-options="r as r.text for r in vesselList" style="width: 200px;">
                                   </select> -->
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">Sector <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" placeholder="sectorCode" disabled="true"
										ng-model="disbursementAccount.sectorCode" name="sectorCode"
										class="form-control input-sm">
									<!-- <selectivity list="sectorList"
										property="disbursementAccount.sectorCode"
										ng-model="disbursementAccount.sectorCode" id="sectorCode"
										name="sectorCode" object="tempDropDownObj" validation="required"
										friendly-name="sectorCode" form-name="disbursementAccountForm"></selectivity> -->
								</div>
							</div>
							
							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-4">
									Slot A/C <span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<!--                  <input type="text" placeholder="Search Slot A/C" ng-model="disbursementAccount.slotAccCode" name="slotAccCode"
                                                        typeahead="c  as c.vesselName for c in vesselList | filter:$viewValue | limitTo:10"  typeahead-on-select='getVoyage($item, $model, $label)'
                                                        class="form-control input-sm" required > -->
									<selectivity list="slotAccList"
										property="disbursementAccount.slotAccCode" disabled="true"
										ng-model="disbursementAccount.slotAccCode" id="slotAccCode"
										name="slotAccCode" validation="required"
										friendly-name="Slot A/C" form-name="disbursementAccountForm"></selectivity>
								</div>
							</div>
							<!-- <div class="form-group">
	        					 <label class="col-md-4 control-label">Party Invoice No.
	         					 	 <span style="color: red;">*</span>
                                 </label>
	                             <div class="col-md-5">
		                             <input type="text" class="form-control input-sm" name="partyInvoiceNo"  ng-model="disbursementAccount.partyInvoiceNo"  
		                             validation="required" friendly-name="Party Invoice No." form-name="disbursementAccountForm" id="partyInvoiceNo">
	                             </div>
                            </div>  
                            <div class="form-group">
                              <label class="col-md-4 control-label">Purchase No.
                                
                                 </label>
                              <div class="col-md-5">
                               <input type="text" class="form-control input-sm" name="purchaseNo"  ng-model="disbursementAccount.purchaseNo"  
                               id="purchaseNo">
                              </div>
                            </div>   -->
							<div class="form-group">
								<label class="col-md-4 control-label">Currency </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label">{{disbursementAccount.currencyCode}}</label>
									<!-- <selectivity  list="currencyList" property="disbursementAccount.currencyCode" ng-model="disbursementAccount.currencyCode" id="currencyCode"  name="currencyCode" object="tempDropDownObj" validation="required" friendly-name="Currency" form-name="disbursementAccountForm"></selectivity> -->
								</div>
							</div>
							<!-- <div class="form-group">
                              <label class="col-md-4 control-label">Description
                                 
                                 </label>
                              <div class="col-md-5">
                               <textarea ng-model="disbursementAccount.description" name="description" class="custom-scroll width_100" rows="2" 
                                     id="description"></textarea>
                              </div>
                            </div> -->
							<div class="form-group">
								<label class="col-md-4 control-label">Arrival Date </label>
								<div class="col-md-5">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control"
											ng-model="disbursementAccount.arrivalDate"
											placeholder="dd/mm/yyyy" id="arrivalDate" name="arrivalDate"
											value="{{disbursementAccount.arrivalDate}}"
											friendly-name="Arrival Date" readonly
											form-name="disbursementAccountForm" /> <span
											class="input-group-addon"> 
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">GRT </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="grt" readonly
										ng-model="disbursementAccount.grt" id="grt">
								</div>
							</div>
							
							
							
							<!-- <div class="col-sm-12 col-md-6 col-lg-6">
						<div class="" ng-repeat="(tIndex, filelist) in quotation.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.quotation!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div>
											
											<div ng-if="filelist.quotation==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
					</div> -->
							
							
							<div class="form-group" >
								<label class="col-md-5 control-label">Files
								</label>
								<div class="col-md-7">
									<div class="form-group">
								<div class=""ng-repeat="(tIndex, filelist) in disbursementAccount.files">
									<a id="tbnewExport{{tIndex}}" style="display: none"
										href="filePath/{{disbursementAccount.disbursemnetCode}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a>
									<div ng-if="filelist.disbursementAccount!=''">
										{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
											style="color: green">{{filelist.filename}}</a>
									</div>

									<div ng-if="filelist.disbursementAccount==''" style="margin-top: 7px;">
										<a style="color: green" href="{{filelist.filepath}}/{{filelist.filename}}"  download="">{{filelist.filename}}</a>
<!-- 										<button class="btn btn-default input-sm" type="button" -->
<!-- 											ng-click="deleteuploadfiles(filelist.filename)" -->
<!-- 											data-toggle="tooltip" title="Delete file"> -->
<!-- 											<i class="fa fa-trash"></i> -->
<!-- 										</button> -->
									</div>

								</div>
							</div>

								</div>
							</div>
							
							<!-- <div class="form-group">
								<label class="col-md-4 control-label">File Upload </label>
								<div class="col-md-7">
									

									<div class=""
										ng-repeat="(tIndex, filelist) in disbursementAccount.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist}}"
											download="{{filelist}}"></a>
										<div ng-if="filelist.disbursementid!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">1320.pdf</a>
										</div>

										<div ng-if="filelist.disbursementid==''">
											{{tIndex+1}} ) <a style="color: green">{{filelist}}</a>
																							<button class="btn btn-default input-sm" type="button"
																						ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
																						<i class="fa fa-trash"></i>
																					</button>

										</div>

									</div>
								</div>
							</div> -->
								
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Company <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="companyList" disabled="true"
										ng-model="disbursementAccount.companyCode" 
										property="disbursementAccount.companyCode" id="companyCode"
										name="companyCode" validation="required"
										friendly-name="Company" form-name="disbursementAccountForm"></selectivity>
								</div>
							</div>
							<!-- <div class="form-group">
                               <label class="col-md-4 control-label">Type</label>
                               <div class="col-md-5">
                                 <div class="radio radio-inline">
                                   <label class="i-checks">
                                       <input type="radio" class="radiobox style-0" ng_model="disbursementAccount.disbursementMode" value="P" name="disbursementMode" checked="checked"   >
                                        <i></i>
                                     Proforma
                                   </label>
                                  </div>
                                  <div class="radio  radio-inline">
                                   <label class="i-checks">
                                     <input type="radio" class="radiobox style-0" ng_model="disbursementAccount.disbursementMode" value="F" name="voyageType" >
                                     <i></i>
                                      Final 
                                   </label>
                                 </div>
                               </div>
                              </div>  -->
							<div class="form-group">
								<label class="col-md-4 control-label">Month/Year <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-3">
									<selectivity list="monthList" disabled="true"
										property="disbursementAccount.month"
										ng-model="disbursementAccount.month" id="month" name="month"
										validation="required" friendly-name="Month"
										form-name="disbursementAccountForm"></selectivity>
								</div>
								<div class="col-md-2">
									<selectivity list="yearList" disabled="true"
										property="disbursementAccount.year"
										ng-model="disbursementAccount.year" id="year" name="year"
										validation="required" friendly-name="year"
										form-name="disbursementAccountForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Voyage <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<!-- <input type="text" placeholder="Search Voyage" ng-model="disbursementAccount.voyageNo" name="voyageNo" 
                                          typeahead="c  as c.voyageNo for c in voyageList | filter:$viewValue | limitTo:10"  typeahead-on-select='getPort($item, $model, $label)'
                                          class="form-control input-sm" required >   -->
									<selectivity list="voyageList" disabled="true"
										property="disbursementAccount.voyageNo"
										ng-model="disbursementAccount.voyageNo" id="voyageNo"
										name="voyageNo" validation="required" friendly-name="Voyage"
										form-name="disbursementAccountForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Port <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<!--                               <input type="text" placeholder="Search Port" ng-model="disbursementAccount.portCode" name="portCode"
                                                        typeahead="c  as c.portCode for c in portList | filter:$viewValue | limitTo:10"  
                                                        class="form-control input-sm" required > -->
									<selectivity list="portList" disabled="true"
										property="disbursementAccount.portCode"
										ng-model="disbursementAccount.portCode" id="portCode"
										name="portCode" object="tempDropDownObj" validation="required"
										friendly-name="Port" form-name="disbursementAccountForm"></selectivity>
								</div>
							</div>
							<!-- <div class="form-group">
        						<label class="col-md-4 control-label">Party Invoice Date
         							<span style="color: red;">*</span>
        						</label>
        						<div class="col-md-5">
                               <div class='input-group date datetimepick'>
                                 <input type="text" class="form-control" ng-model="disbursementAccount.partyInvoiceDate" placeholder="dd/mm/yyyy" id="partyInvoiceDate" name="partyInvoiceDate" friendly-name="Party Invoice Date" form-name="disbursementAccountForm"
                                   value="{{disbursementAccount.partyInvoiceDate}}" /> <span class="input-group-addon"> <span
                                   class="glyphicon glyphicon-calendar"> </span>
                                  </span>
                                </div>
	         					       						
        						</div>
       						</div>
                            <div class="form-group">
                             <label class="col-md-4 control-label">Due Date
                              
                             </label>
                             <div class="col-md-5">
                             <div class='input-group date datetimepick'>
                                 <input type="text" class="form-control" ng-model="disbursementAccount.dueDate" placeholder="dd/mm/yyyy" id="dueDate"
                                   value="{{disbursementAccount.dueDate}}" /> <span class="input-group-addon"> <span
                                   class="glyphicon glyphicon-calendar"> </span>
                                  </span>
                                </div>
                             </div>
                            </div> -->
							<div class="form-group">
								<label class="col-md-4 control-label">Exchange Rate <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm text-right"
										name="exchangeRate"
										ng-model="disbursementAccount.exchangeRate"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" readonly
										validation="required" friendly-name="Exchange Rate"
										form-name="disbursementAccountForm" id="exchangeRate"
										ng-keyup="exchageratehdr(disbursementAccount.exchangeRate)"
										ng-blur="exchageratehdrVal(disbursementAccount.exchangeRate)">
								</div>
							</div>
							<!-- <div class="form-group">
                             <label class="col-md-4 control-label">Amount TC
                               
                             </label>
                             <div class="col-md-5">
                               <input type="text" class="form-control input-sm" name="amountLocal"  ng-model="disbursementAccount.amountLocal" 
                               validator="required" valid-method="submit" message-id="amountLocal" id="amountLocal">    
                               
                                <input type="text" class="form-control input-sm text-right" ng-model="disbursementAccount.amountLocal" readonly="readonly"
                               name="amountLocal" ng-keyup="amountLocalCalculation(disbursementAccount.amountLocal)" form-name="disbursementAccountForm" 
                               validation="numeric|required" ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" friendly-name="Amount TC" >            
                             </div>
                            </div> -->
							<!--  <div class="form-group">
                             <label class="col-md-4 control-label">Amount BC
                               
                             </label>
                             <div class="col-md-5">
                               <input type="text" class="form-control input-sm" name="amountUsd"  ng-model="disbursementAccount.amountUsd" 
                               validator="required" valid-method="submit" message-id="amountUsd" id="amountUsd">
                               
                                 <input type="text" class="form-control input-sm text-right" ng-model="disbursementAccount.amountUsd" readonly="readonly"
                               name="amountUsd" ng-keyup="amountCalculation(disbursementAccount.amountUsd)" form-name="disbursementAccountForm" 
                               validation="numeric|required" ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" friendly-name="Amount BC" >                
                             </div>
                            </div> -->
							<div class="form-group">
								<label class="col-md-4 control-label">Sailed Date </label>
								<div class="col-md-5">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control"
											ng-model="disbursementAccount.sailedDate" readonly
											placeholder="dd/mm/yyyy" id="sailedDate"
											value="{{disbursementAccount.sailedDate}}" /> <span
											class="input-group-addon"> 
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">NRT </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="nrt" readonly
										ng-model="disbursementAccount.nrt" id="nrt">
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="table-responsive">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th class="width_10">NO.OF CONTAINERS</th>
								<th class="width_5 text-center">M20</th>
								<th class="width_5 text-center">M40</th>
								<th class="width_5 text-center">M45</th>
								<th class="width_5 text-center">D20</th>
								<th class="width_5 text-center">D40</th>
								<th class="width_5 text-center">D45</th>
								<th class="width_5 text-center">R20</th>
								<th class="width_5 text-center">R40</th>
								<th class="width_5 text-center">OOG20</th>
								<th class="width_5 text-center">OOG40</th>
								<th class="width_5 text-center">RI20</th>
								<th class="width_5 text-center">RI40</th>
								<th class="width_5 text-center">FLEXI20</th>
								<th class="width_5 text-center">FLEXI40</th>
								<th class="width_5 text-center">IM20</th>
								<th class="width_5 text-center">IM40</th>
								<th class="width_5 text-center">OOG SLOT LOSS</th>
								<th class="width_5 text-center">TOTAL20</th>
								<th class="width_5 text-center">TOTAL40</th>
								<th class="width_5 text-center">Total Teus</th>
							</tr>
						</thead>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.containerList"
							ng-if='disbursementAccount.containerList.length>2'>
							<tr>
								<td>
									<div class="row">
										<div class="col-xs-12">
										<a data-ng-click="exportContainer(row.buttonOperation)" ng-if="row.buttonOperation!=Total"
										id="daloading" href="filePath/DA Loading Details.xlsx" download="DA Loading Details.xlsx">
		             <span tooltip="{{row.buttonOperation}}" class="tool-tip-span font-blue">{{row.buttonOperation}}</span>
		         </a>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="m20"
												readonly="readonly" data-ng-model="row.m20" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="m40"
												readonly="readonly" data-ng-model="row.m40" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="m45"
												readonly="readonly" data-ng-model="row.m45" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="d20"
												readonly="readonly" data-ng-model="row.d20" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="d40"
												readonly="readonly" data-ng-model="row.d40" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="d45"
												readonly="readonly" data-ng-model="row.d45" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="r20"
												readonly="readonly" data-ng-model="row.r20" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="r40"
												readonly="readonly" data-ng-model="row.r40" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="oog20"
												readonly="readonly" data-ng-model="row.oog20" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="oog40"
												readonly="readonly" data-ng-model="row.oog40" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="ri20"
												readonly="readonly" data-ng-model="row.rI20" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="ri40"
												readonly="readonly" data-ng-model="row.rI40" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												name="flexi20" readonly="readonly"
												data-ng-model="row.flexi20" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												name="flexi40" readonly="readonly"
												data-ng-model="row.flexi40" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="im20"
												readonly="readonly" data-ng-model="row.im20" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="im40"
												readonly="readonly" data-ng-model="row.im40" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												name="oogslotLoss" readonly="readonly"
												data-ng-model="row.oogslotLoss" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												name="total20" readonly="readonly"
												data-ng-model="row.total20" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												name="total40" readonly="readonly"
												data-ng-model="row.total40" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												name="totalTues" readonly="readonly"
												data-ng-model="row.totalTues" />
										</div>
									</div>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
				<div class="table-responsive clear">
					<table class="table table-striped b-t b-light">
						<thead>
						
						
						


							<tr >

								<th colspan=5></th>
								<th colspan=2 class="text-center">Actual</th>
								<th colspan=2 class="text-center">As Per System</th>

							</tr>
						
						
<!-- 						<tr> -->
						
<!-- 						<th colspan=7> </th> -->
					
<!-- 						<th colspan=2 class="text-center">  As Per System </th> -->
						
<!-- 						</tr> -->
						
<!-- 							<tr ng-if="disbursementAccount.companyCode =='C0001'" > -->
						
<!-- 						<th colspan=5> </th> -->
<!-- 						<th colspan=2 class="text-center" > Approved</th> -->
<!-- 						<th colspan=1> </th> -->
<!-- 						<th colspan=2 class="text-center">Estimate  </th> -->
<!-- 						<th colspan=2 class="text-center"> </th> -->
						
<!-- 						</tr> -->
						
							<tr>
								<!-- <th colspan=1 class="width_1"></th> -->
								<!-- <th colspan=1  class="width_1 text-center">SI.No</th> -->
								<th colspan=1 class="width_13 text-center">Expense Type<span
									style="color: red;">*</span></label></th>
								<th colspan=1 class="width_13 text-center">Expense<span
									style="color: red;">*</span></label></th>
								<!-- <th colspan=1  class="width_13 text-center">Company<span style="color: red;">*</span></label></th> -->
								<!-- <th colspan=1  class="width_13 text-center">Account Name<span style="color: red;">*</span></label></th> -->
								<!-- <th colspan=1  class="width_10 text-center">Sub Account Code</th> -->
								<!-- <th colspan=1  class="width_10 text-center">Short Details<span style="color: red;">*</span></label></th> -->
								<th colspan=1 class="width_8 text-center" >Party Name</th>
								<th colspan=1 class=" width_8 text-center">Currency</label></th>
								<th colspan=1 class=" width_6 text-center">Rate<span
									style="color: red;">*</span></label></th>
									
								
									
									
									
								
							   <th colspan=1 class="width_8 text-center"  >TC Amt<span	
									style="color: red;">*</span></th>
							   <th colspan=1 class="width_8 text-center"  >BC Amt<span	
									style="color: red;">*</span></th>
									
								<th colspan=1 class="width_5 text-center" ng-show="false">Partial Alloc.</th>
									
									
								<th colspan=1 class="width_8 text-center">TC Amt<span	
									style="color: red;">*</span></label></th>
								<th colspan=1 class="width_8 text-center">BC Amt<span
									style="color: red;">*</span></label></th>
								<!-- {{companyCurrency}} -->
								
								
								<th colspan=1 class="width_8 text-center" ng-show="false">Remarks</th>
								<!-- {{companyCurrency}} -->
								
								
								<!--  <th  colspan=1 class="width_1"></th> -->
							</tr>
						</thead>
						
						<th style="background-color:lightblue;text-align: center;" colspan="14">AGENCY CHARGES</th>
						
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables"
							ng-controller="tableCtrl">
							<tr ng-if="row.expenseType =='EC005'">

								<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqId{{trIndex}}" name="dtlSeqId{{trIndex}}"
												data-ng-model="row.dtlSeqId" disabled />
											<!-- ng-disabled="row.status=='A'" -->
										</div>
									</div>
								</td>

								<td><selectivity list="expenseTypeList"
										property="row.expenseType" id="expenseType{{trIndex}}"
										object="tempDropDownObj" disabled="true">
									ng-model="row.expenseType" name ="expenseType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense Type)'}}" form-name = "disbursementAccountForm"></selectivity></td>

								<td><selectivity list="expenseList" property="row.expense"
										ng-if="isExpSel" id="expense{{trIndex}}"
										object="tempDropDownObj" disabled="true">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity> <input
									type="text" class="form-control input-sm" ng-if="isExpText"
									id="refId{{trIndex}}" name="refId{{trIndex}}"
									data-ng-model="row.expense" disabled /></td>
									
								<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="refId{{trIndex}}" name="refId{{trIndex}}"
												data-ng-model="row.refId" disabled/><!-- ng-disabled="row.status=='A'" -->
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											&nbsp;&nbsp;{{row.currency}}
											<!--      <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" form-name = "disbursementAccountForm"></selectivity> -->
										</div>
									</div>
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"
												ng-keyup="amountCalculationexchange(row.exchangeRate,trIndex,row)"
												ng-blur="amountCalculationexchangeVal(row.exchangeRate,trIndex,row)"
												form-name="disbursementAccountForm"
												name="exchangeRate{{trIndex}}"
												ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}" disabled><!-- ng-disabled="row.status=='A'" -->
										</div>
									</div>
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmount{{trIndex}}" ng-model="row.actualtcAmount | number:2"
												name="tcAmount{{trIndex}}" 
												ng-keyup="actualamountCalculationTCTable(row.actualtcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}" disabled>
										</div>
									</div>
								</td> 
								 <td >
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmount{{trIndex}}" ng-model="row.actualbcAmount | number:2"
												name="actualbcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationBCTable(row.actualbcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}" disabled>
										</div>
									</div>
								</td> 
								
								
								<td class="width_5" ng-show="false">
									<div class="row">
										<div class="col-xs-12">
											<label class="i-checks m-b-none"> <input type="checkbox"
										   ng-click="setBalanceAmt(objTranslationItem)" 
											ng-model="row.allocType" id="allocType{{trIndex}}"><i></i></label>
										</div>
									</div>
								</td>
								
								
								
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmount{{trIndex}}" ng-model="row.tcAmount | number:2"
												name="tcAmount{{trIndex}}" disabled
												ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" readOnly>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-10">
											<input type="text" class="form-control input-sm text-right"
												id="bcAmount{{trIndex}}" ng-model="row.bcAmount | number:2"
												name="bcAmount{{trIndex}}" disabled
												ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" readOnly>
										</div>
									
								
								
								<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5"  ng-if="row.expense=='ED038'">
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="chargesInfo(row)"
												data-toggle="tooltip" data-original-title="Info" tooltip></i>
								</div>
										
										
								<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5"  ng-if="row.expenseType=='EC001' && row.tcAmount > 0">
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="exportPortTariff()"
												data-toggle="tooltip" data-original-title="Port Tariff Details" tooltip></i>
 											 <a id="tbPortExcelExport" style="display: none" href={{disbursementAccount.filePath}} download={{disbursementAccount.fileName}}></a>
 											<!-- <a id="tbPortExcelExport" style="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a> -->
										</div>
								</div>		
								</td>
								
								<td ng-show="false">
									<div class="row" >
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="remarks{{trIndex}}" id="remarks{{trIndex}}"  ng-model="row.remarks" />
										</div>
									</div>
								</td>
							</tr>
							
							<!-- disbursementAccount.indiaPort -->
							<tr ng-show="disbursementAccount.indiaPort" ng-if= "row.expenseType =='EC005'">

								<!--<td> <label class="i-checks m-b-none"> <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-false-value="'N'" ng-true-value="'Y'" name="chkIndTax"
											id="chkIndTax" ng-model="row.chkIndTax"
											ng-click="chkIndTax(row)"> <i></i></label></td> -->
		
								<td colspan="1" ng-if="!isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">Ser.Tax-14% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												id="serviceTax{{trIndex}}" ng-model="row.serviceTax | number:2"
												name="serviceTax" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Service Tax)'}}" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Swachh.Tax -0.5
											% </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="swachhBharatTax{{trIndex}}"
												ng-model="row.swachhBharatTax | number:2"
												name="swachhBharatTax{{trIndex}}" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Krishi.Tax-0.5%
										</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="krishiKalyanTax{{trIndex}}"
												ng-model="row.krishiKalyanTax | number:2"
												name="krishiKalyanTax{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								
								<td ng-if="isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Tax  </label>
										<div class="col-md-3">
											<!-- <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked" name="isInterState"
											ng-model="row.isInterState" ng-click="chkIndTax(row)" ng-disabled="row.status=='A'"> <i></i></label> -->
										</div>
									</div>			
								</td>
							<!-- 	<td colspan="2" ng-if="isGST && row.isInterState">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST"
												name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<td colspan="2" ng-if="isGST && row.isInterState"></td>
							   
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> 
											 </label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST"
												name="sGST" ng-disabled="true" /> -->
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> 
										</label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST"
												name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
								<!-- <td></td> -->
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTax | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTax | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
							</tr>
						</tbody>	
						
						<!-- AGENCY TOTAL -->
						<tbody>
						<tr>
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								
		<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-13 control-label" >Agency Total </label>
												
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencytcWOT | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencybcWOT | number:2" readonly
									name="BC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencytcWOTAsp | number:2" readonly
									name="TC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencybcWOTAsp | number:2" readonly
									name="BC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
						
						<!-- GST -->
						
						<tr ng-if="disbursementAccount.indiaPort">
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								
		<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<label ng-if="disbursementAccount.indiaPort" class="col-md-13 control-label" >GST Total</label>
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencytcTax | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencybcTax | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencytcTaxAsp | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencybcTaxAsp | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
						
							</tr>
							
							<!--  TOTAL -->
							<tr ng-if="disbursementAccount.indiaPort">
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								
		<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<label ng-if="disbursementAccount.indiaPort" class="col-md-13 control-label" style="width: 130px;">Agency Total with GST </label>
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalActualAgencyTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalActualAgencyBCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalAgencyTCAmount | number:2" readonly
									name="TC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalAgencyBCAmount | number:2" readonly
									name="BC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
							
							</tr>
							</tbody>
						
						<th style="background-color:lightblue;text-align: center;" colspan="14">MARINE CHARGES</th>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables"
							ng-controller="tableCtrl">
							<tr ng-if="row.expenseType =='EC001' && (row.chargeExpType =='PORT EXPENSES' || row.chargeExpType == null || row.chargeExpType =='' || row.chargeExpType ==undefined)">
							
							<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqId{{trIndex}}" name="dtlSeqId{{trIndex}}"
												data-ng-model="row.dtlSeqId" disabled />
											<!-- ng-disabled="row.status=='A'" -->
										</div>
									</div>
								</td>

								<td><selectivity list="expenseTypeList"
										property="row.expenseType" id="expenseType{{trIndex}}"
										object="tempDropDownObj" disabled="true">
									ng-model="row.expenseType" name ="expenseType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense Type)'}}" form-name = "disbursementAccountForm"></selectivity></td>

								<td><selectivity list="expenseList" property="row.expense"
										ng-if="isExpSel" id="expense{{trIndex}}"
										object="tempDropDownObj" disabled="true">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity> <input
									type="text" class="form-control input-sm" ng-if="isExpText"
									id="refId{{trIndex}}" name="refId{{trIndex}}"
									data-ng-model="row.expense" disabled /></td>
									
								<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="refId{{trIndex}}" name="refId{{trIndex}}"
												data-ng-model="row.refId" disabled/><!-- ng-disabled="row.status=='A'" -->
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											&nbsp;&nbsp;{{row.currency}}
											<!--      <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" form-name = "disbursementAccountForm"></selectivity> -->
										</div>
									</div>
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"
												ng-keyup="amountCalculationexchange(row.exchangeRate,trIndex,row)"
												ng-blur="amountCalculationexchangeVal(row.exchangeRate,trIndex,row)"
												form-name="disbursementAccountForm"
												name="exchangeRate{{trIndex}}"
												ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}" disabled><!-- ng-disabled="row.status=='A'" -->
										</div>
									</div>
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmount{{trIndex}}" ng-model="row.actualtcAmount | number:2"
												name="tcAmount{{trIndex}}" 
												ng-keyup="actualamountCalculationTCTable(row.actualtcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}" disabled>
										</div>
									</div>
								</td> 
								 <td >
									<div class="row">
										<div class="col-xs-10">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmount{{trIndex}}" ng-model="row.actualbcAmount | number:2"
												name="actualbcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationBCTable(row.actualbcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}" disabled>
										</div>
									 
								
								<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" ng-if="row.expense=='ED038'">
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="chargesInfo(row)"
												data-toggle="tooltip" data-original-title="Info" tooltip></i>
								</div>
										
										
									<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" ng-if="row.expenseType=='EC001' && row.tcAmount > 0">
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="exportPortTariff()"
												data-toggle="tooltip" data-original-title="Port Tariff Details" tooltip></i>
												 <a id="tbPortExcelExport" style="display: none" href={{disbursementAccount.filePath}} download={{disbursementAccount.fileName}}></a>
 											<!-- <a id="tbPortExcelExport" style="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a> -->
									</div>
								 </div>
								</td>		
								
								<td class="width_5" ng-show="false">
									<div class="row">
										<div class="col-xs-12">
											<label class="i-checks m-b-none"> <input type="checkbox"
										   ng-click="setBalanceAmt(objTranslationItem)" 
											ng-model="row.allocType" id="allocType{{trIndex}}"><i></i></label>
										</div>
									</div>
								</td>
								
								
								
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmount{{trIndex}}" ng-model="row.tcAmount | number:2"
												name="tcAmount{{trIndex}}" disabled
												ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" readOnly>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="bcAmount{{trIndex}}" ng-model="row.bcAmount | number:2"
												name="bcAmount{{trIndex}}" disabled
												ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" readOnly>
										</div>
									</div>
								</td>
								
								<td ng-show="false">
									<div class="row" >
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="remarks{{trIndex}}" id="remarks{{trIndex}}"  ng-model="row.remarks" />
										</div>
									</div>
								</td>
							</tr>
							
							<!-- disbursementAccount.indiaPort -->
							<tr ng-show="disbursementAccount.indiaPort" ng-if= "row.expenseType =='EC001' && (row.chargeExpType =='PORT EXPENSES' || row.chargeExpType == null || row.chargeExpType =='' || row.chargeExpType ==undefined)">

								<!--<td> <label class="i-checks m-b-none"> <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-false-value="'N'" ng-true-value="'Y'" name="chkIndTax"
											id="chkIndTax" ng-model="row.chkIndTax"
											ng-click="chkIndTax(row)"> <i></i></label></td> -->
		
								<td colspan="1" ng-if="!isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">Ser.Tax-14% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												id="serviceTax{{trIndex}}" ng-model="row.serviceTax | number:2"
												name="serviceTax" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Service Tax)'}}" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Swachh.Tax -0.5
											% </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="swachhBharatTax{{trIndex}}"
												ng-model="row.swachhBharatTax | number:2"
												name="swachhBharatTax{{trIndex}}" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Krishi.Tax-0.5%
										</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="krishiKalyanTax{{trIndex}}"
												ng-model="row.krishiKalyanTax | number:2"
												name="krishiKalyanTax{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								
								<td ng-if="isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Tax  </label>
										<div class="col-md-3">
											<!-- <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked" name="isInterState"
											ng-model="row.isInterState" ng-click="chkIndTax(row)" ng-disabled="row.status=='A'"> <i></i></label> -->
										</div>
									</div>			
								</td>
							<!-- 	<td colspan="2" ng-if="isGST && row.isInterState">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST"
												name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<td colspan="2" ng-if="isGST && row.isInterState"></td>
							   
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> 
											 </label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST"
												name="sGST" ng-disabled="true" /> -->
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> 
										</label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST"
												name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
								<!-- <td></td> -->
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTax | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTax | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
							</tr>
						</tbody>		
						
						<!-- ADDED BY SUGAND - DA RELATED CHANGES -->
							<tbody>
							
							<!-- PORT TOTAL -->
							
								<tr>
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								
		<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-13 control-label" >Port Total </label>
												
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="porttcWOT | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="portbcWOT | number:2" readonly
									name="BC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="porttcWOTAsp | number:2" readonly
									name="TC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="portbcWOTAsp | number:2" readonly
									name="BC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
							
							
							
							<!-- GST -->
							
							<tr ng-if="disbursementAccount.indiaPort">
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								
		<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<label ng-if="disbursementAccount.indiaPort" class="col-md-13 control-label" >GST Total</label>
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="porttcTax | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="portbcTax | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="porttcTaxAsp | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="portbcTaxAsp | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
							
							
							
							<!-- TOTAL WITH GST -->
							
							<tr ng-if="disbursementAccount.indiaPort">
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								
		<td>	
		
		
									<div class="row">
										<div class="col-xs-17">
											<label ng-if="disbursementAccount.indiaPort" class="col-md-13 control-label" >Port Total with GST </label>
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalActualPortTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalActualPortBCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalPortTCAmount | number:2" readonly
									name="TC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalPortBCAmount | number:2" readonly
									name="BC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
							</tbody>
						
						<th style="background-color:lightblue;text-align: center;" colspan="14">TERMINAL/CONTAINER</th>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables"
							ng-controller="tableCtrl">
							<tr ng-if="row.expenseType =='EC001' && row.chargeExpType =='TERMINAL/CONTAINER'">
							
							<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqId{{trIndex}}" name="dtlSeqId{{trIndex}}"
												data-ng-model="row.dtlSeqId" disabled />
											<!-- ng-disabled="row.status=='A'" -->
										</div>
									</div>
								</td>

								<td><selectivity list="expenseTypeList"
										property="row.expenseType" id="expenseType{{trIndex}}"
										object="tempDropDownObj" disabled="true">
									ng-model="row.expenseType" name ="expenseType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense Type)'}}" form-name = "disbursementAccountForm"></selectivity></td>

								<td><selectivity list="expenseList" property="row.expense"
										ng-if="isExpSel" id="expense{{trIndex}}"
										object="tempDropDownObj" disabled="true">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity> <input
									type="text" class="form-control input-sm" ng-if="isExpText"
									id="refId{{trIndex}}" name="refId{{trIndex}}"
									data-ng-model="row.expense" disabled /></td>
									
								<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="refId{{trIndex}}" name="refId{{trIndex}}"
												data-ng-model="row.refId" disabled/><!-- ng-disabled="row.status=='A'" -->
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											&nbsp;&nbsp;{{row.currency}}
											<!--      <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" form-name = "disbursementAccountForm"></selectivity> -->
										</div>
									</div>
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"
												ng-keyup="amountCalculationexchange(row.exchangeRate,trIndex,row)"
												ng-blur="amountCalculationexchangeVal(row.exchangeRate,trIndex,row)"
												form-name="disbursementAccountForm"
												name="exchangeRate{{trIndex}}"
												ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}" disabled><!-- ng-disabled="row.status=='A'" -->
										</div>
									</div>
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmount{{trIndex}}" ng-model="row.actualtcAmount | number:2"
												name="tcAmount{{trIndex}}" 
												ng-keyup="actualamountCalculationTCTable(row.actualtcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}" disabled>
										</div>
									</div>
								</td> 
								 <td >
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmount{{trIndex}}" ng-model="row.actualbcAmount | number:2"
												name="actualbcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationBCTable(row.actualbcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}" disabled>
										</div>
									</div>
								</td> 
								
								
								<td class="width_5" ng-show="false">
									<div class="row">
										<div class="col-xs-12">
											<label class="i-checks m-b-none"> <input type="checkbox"
										   ng-click="setBalanceAmt(objTranslationItem)" 
											ng-model="row.allocType" id="allocType{{trIndex}}"><i></i></label>
										</div>
									</div>
								</td>
								
								
								
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmount{{trIndex}}" ng-model="row.tcAmount | number:2"
												name="tcAmount{{trIndex}}" disabled
												ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" readOnly>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-10">
											<input type="text" class="form-control input-sm text-right"
												id="bcAmount{{trIndex}}" ng-model="row.bcAmount | number:2"
												name="bcAmount{{trIndex}}" disabled
												ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" readOnly>
										</div>
										
										<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" ng-if="row.expense=='ED038'">
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="chargesInfo(row)"
												data-toggle="tooltip" data-original-title="Info" tooltip></i>
										</div>
										
										
									<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" ng-if="row.expenseType=='EC001' && row.tcAmount > 0">
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="exportPortTariff()"
												data-toggle="tooltip" data-original-title="Port Tariff Details" tooltip></i>
 											 <a id="tbPortExcelExport" style="display: none" href={{disbursementAccount.filePath}} download={{disbursementAccount.fileName}}></a>
 											<!-- <a id="tbPortExcelExport" style="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a> -->
										</div>
										
									</div>
								</td>
								
								<td ng-show="false">
									<div class="row" >
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="remarks{{trIndex}}" id="remarks{{trIndex}}"  ng-model="row.remarks" />
										</div>
									</div>
								</td>
							
							</tr>
							
							<!-- disbursementAccount.indiaPort -->
							<tr ng-show="disbursementAccount.indiaPort" ng-if= "row.expenseType =='EC001' && row.chargeExpType =='TERMINAL/CONTAINER' && row.tcTax>0">

								<!--<td> <label class="i-checks m-b-none"> <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-false-value="'N'" ng-true-value="'Y'" name="chkIndTax"
											id="chkIndTax" ng-model="row.chkIndTax"
											ng-click="chkIndTax(row)"> <i></i></label></td> -->
		
								<td colspan="1" ng-if="!isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">Ser.Tax-14% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												id="serviceTax{{trIndex}}" ng-model="row.serviceTax | number:2"
												name="serviceTax" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Service Tax)'}}" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Swachh.Tax -0.5
											% </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="swachhBharatTax{{trIndex}}"
												ng-model="row.swachhBharatTax | number:2"
												name="swachhBharatTax{{trIndex}}" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Krishi.Tax-0.5%
										</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="krishiKalyanTax{{trIndex}}"
												ng-model="row.krishiKalyanTax | number:2"
												name="krishiKalyanTax{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								
								<td ng-if="isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Tax  </label>
										<div class="col-md-3">
											<!-- <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked" name="isInterState"
											ng-model="row.isInterState" ng-click="chkIndTax(row)" ng-disabled="row.status=='A'"> <i></i></label> -->
										</div>
									</div>			
								</td>
							<!-- 	<td colspan="2" ng-if="isGST && row.isInterState">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST"
												name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<td colspan="2" ng-if="isGST && row.isInterState"></td>
							   
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> 
											 </label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST"
												name="sGST" ng-disabled="true" /> -->
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> 
										</label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST"
												name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
								<!-- <td></td> -->
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTax | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTax | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
							</tr>
						</tbody>	
						
						<tbody
							ng-repeat="(trIndex, rowOpr) in disbursementAccount.operationtables"
							ng-controller="tableCtrl">
							<tr>
								<!-- <td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="rowOpr.select" ng-disabled="rowOpr.statusOpr=='A'"><i></i></label></td> -->
								<!--   <td><label class="m-b-none" ng-model="row.siNo">{{row.siNo}}</label></td> -->
								<!-- <td>
          <selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
         </td> -->
								<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqIdOpr{{trIndex}}" name="dtlSeqIdOpr{{trIndex}}"
												data-ng-model="row.dtlSeqIdOpr" disabled/><!-- ng-disabled="rowOpr.statusOpr=='A'" -->
										</div>
									</div>
								</td>
								<td><selectivity list="OperationexpenseTypeList"
										property="rowOpr.expenseTypeOpr" id="expenseTypeOpr{{trIndex}}"
										object="tempDropDownObj" disabled="true"
									ng-model="row.expenseType" name ="expenseType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense Type)'}}" form-name = "disbursementAccountForm"></selectivity></td>
								
								
								<td><selectivity list="expenseListOpr" property="rowOpr.expenseOpr"
									id="expenseOpr{{trIndex}}"
										
										disabled="rowOpr.isDisabled || rowOpr.statusOpr=='A'"
									ng-model="rowOpr.expenseOpr" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity> </td>
								
								
								
								<!-- <td><selectivity list="expenseListOpr" property="rowOpr.expenseOpr" ng-if="isExpSel" 
										id="expenseOpr{{trIndex}}" object="tempDropDownObj"
										disabled="true">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity>
									
									<input type="text" class="form-control input-sm"   ng-if="isExpTextOpr" 
												id="refIdOpr{{trIndex}}" name="refIdOpr{{trIndex}}"
												data-ng-model="rowOpr.expenseOpr" disabled/>
									
									
									
									</td> -->
								<!-- <td>
              <selectivity list="companyList" property="row.companyCode" id="companyCode{{trIndex}}"
              ng-model="row.companyCode" name ="companyCode{{trIndex}}" validation="required"
              friendly-name="{{ 'Row' + $index + '(Company)'}}" form-name = "disbursementAccountForm"></selectivity>
             </td> -->
								<!-- <td>
              <selectivity list="accountList" property="row.accountHeadCode" id="accountHeadCode{{trIndex}}" object="account"
              ng-model="row.accountHeadCode" name ="accountHeadCode{{trIndex}}" validation="required"
              friendly-name="{{ 'Row' + $index + '(Account Head)'}}" form-name = "disbursementAccountForm"></selectivity>
             </td> -->
								<!-- <td>
              <selectivity list="row.subAccountCodeList" property="row.subAccountCode" id="subAccountCode{{trIndex}}" object="subAccount" disabled = "!row.isSubAccountCode"></selectivity>
             </td> -->
<!-- 								<td class="width_10"> -->
<!-- 									<div class="row"> -->
<!-- 										<div class="col-xs-12"> -->
<!-- 											<input type="text" class="form-control input-sm" maxlength="200" -->
<!-- 												id="invoiceNo{{trIndex}}" name="invoiceNo{{trIndex}}" -->
<!-- 												data-ng-model="row.invoiceNo" ng-disabled="row.status=='A'"/> -->
<!-- 										</div> -->
<!-- 									</div> -->
<!-- 								</td> -->
								<td class="width_10"  >
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="refIdOpr{{trIndex}}" name="refIdOpr{{trIndex}}"
												data-ng-model="rowOpr.refIdOpr" disabled/><!-- ng-disabled="rowOpr.status=='A'" -->
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											&nbsp;&nbsp;{{rowOpr.currencyOpr}}
											<!--      <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" form-name = "disbursementAccountForm"></selectivity> -->
										</div>
									</div>
								</td>
								
							
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="exchangeRateOpr{{trIndex}}" ng-model="rowOpr.exchangeRateOpr"
												ng-keyup="amountCalculationexchangeOpr(rowOpr.exchangeRateOpr,trIndex,rowOpr)"
												ng-blur="amountCalculationexchangeValOpr(rowOpr.exchangeRateOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												name="exchangeRateOpr{{trIndexOpr}}"
												ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}" disabled><!-- ng-disabled="rowOpr.status=='A'" -->
										</div>
									</div>
								</td>
								
						
								
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmountOpr{{trIndex}}" ng-model="rowOpr.actualtcAmountOpr | number:2"
												name="tcAmount{{trIndex}}" 
												ng-keyup="actualamountCalculationTCTable(rowOpr.actualtcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}" disabled>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmountOpr{{trIndex}}" ng-model="rowOpr.actualbcAmountOpr | number:2"
												name="actualbcAmountOpr{{trIndex}}"
												ng-keyup="actualamountCalculationBCTableOpr(rowOpr.actualbcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}" disabled>
										</div>
									</div>
								</td>
								
								
								<td class="width_5" ng-show="false">
									<div class="row">
										<div class="col-xs-12">
											<label class="i-checks m-b-none"> <input type="checkbox"
										   ng-click="setBalanceAmt(objTranslationItem)" 
											ng-model="rowOpr.allocType" id="allocType{{trIndex}}"><i></i></label>
										</div>
									</div>
								</td>
								
								
								
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmountOpr{{trIndex}}" ng-model="rowOpr.tcAmountOpr | number:2"
												name="tcAmountOpr{{trIndex}}" disabled
												ng-keyup="amountCalculationTCTable(rowOpr.tcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" readOnly>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-10">
											<input type="text" class="form-control input-sm text-right"
												id="bcAmountOpr{{trIndex}}" ng-model="rowOpr.bcAmountOpr | number:2"
												name="bcAmountOpr{{trIndex}}" disabled
												ng-keyup="amountCalculationBCTableOpr(rowOpr.bcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" readOnly>
										</div>
										
										<div>
										
										<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
											ng-if="((rowOpr.expenseTypeOpr=='EC008' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC009' && rowOpr.tcAmountOpr > 0) ||
												   (rowOpr.expenseTypeOpr=='EC014' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC013' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC015' && rowOpr.tcAmountOpr > 0) ||
												   (rowOpr.expenseTypeOpr=='EC012' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC017' && rowOpr.tcAmountOpr > 0)) || (rowOpr.expenseTypeOpr=='EC019' && rowOpr.tcAmountOpr > 0)|| 
												   (rowOpr.expenseTypeOpr=='EC022' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC024' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC025' && rowOpr.tcAmountOpr > 0)">
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="chargesOprInfo(rowOpr,disbursementAccount)"
												data-toggle="tooltip" data-original-title="Info" tooltip></i>
										</div>
										
										<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
											ng-if="((rowOpr.expenseTypeOpr=='EC003' || rowOpr.expenseTypeOpr=='EC018') && rowOpr.tcAmountOpr > 0)"> 
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="thcDialog(rowOpr,disbursementAccount)"
												data-toggle="tooltip" data-original-title="THC Details" tooltip></i>
												<div class="test"></div>
<!-- 												ng-click="thcCostDetails(rowOpr,disbursementAccount)"
 -->										</div>
										</div>
										
										<div ng-if="((rowOpr.expenseTypeOpr=='EC015' && (disbursementAccount.portCode.indexOf('KRPUS')>0 || disbursementAccount.portCode.indexOf('KRKAN')>0) && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC019' && (disbursementAccount.portCode.indexOf('KRPUS')>0 || disbursementAccount.portCode.indexOf('KRKAN')>0) && rowOpr.tcAmountOpr > 0) || 
												   (rowOpr.expenseTypeOpr=='EC013' && (disbursementAccount.portCode.indexOf('KRPUS')>0 || disbursementAccount.portCode.indexOf('KRKAN')>0) && rowOpr.tcAmountOpr > 0) || 
												   (rowOpr.expenseTypeOpr=='EC012' && (disbursementAccount.portCode.indexOf('CNSHA')>0 || disbursementAccount.portCode.indexOf('CNNGB')>0 || disbursementAccount.portCode.indexOf('CNSHK')>0
												   || disbursementAccount.portCode.indexOf('CNTAO')>0	|| disbursementAccount.portCode.indexOf('CNXMN')>0 || disbursementAccount.portCode.indexOf('CNDCB')>0) && rowOpr.tcAmountOpr > 0))">
									<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
											ng-if="((rowOpr.expenseTypeOpr=='EC015' && (disbursementAccount.portCode.indexOf('KRPUS')>0 || disbursementAccount.portCode.indexOf('KRKAN')>0) && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC019' && (disbursementAccount.portCode.indexOf('KRPUS')>0 || disbursementAccount.portCode.indexOf('KRKAN')>0) && rowOpr.tcAmountOpr > 0) || 
												   (rowOpr.expenseTypeOpr=='EC013' && (disbursementAccount.portCode.indexOf('KRPUS')>0 || disbursementAccount.portCode.indexOf('KRKAN')>0) && rowOpr.tcAmountOpr > 0) || 
												   (rowOpr.expenseTypeOpr=='EC012' && (disbursementAccount.portCode.indexOf('CNSHA')>0 || disbursementAccount.portCode.indexOf('CNNGB')>0 || disbursementAccount.portCode.indexOf('CNSHK')>0
												   || disbursementAccount.portCode.indexOf('CNTAO')>0	|| disbursementAccount.portCode.indexOf('CNXMN')>0 || disbursementAccount.portCode.indexOf('CNDCB')>0) && rowOpr.tcAmountOpr > 0))">
											<i class="fa fa-info-circle text-primary" style="color:red"
												style="cursor: pointer;" ng-click="additionalCharge(rowOpr,disbursementAccount)"
												data-toggle="tooltip" data-original-title="Additional Charge" tooltip></i>
										</div>
										
										
										<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
                             ng-if="(rowOpr.expenseTypeOpr=='EC009' && rowOpr.tcAmountOpr > 0)">
                             <i class="fa fa-refresh text-primary" style="color:red"
							style="cursor: pointer;"  ng-click="refershdata()"
							data-toggle="tooltip" data-original-title="Refresh" tooltip></i>
                             <!-- <button type="button" class="btn btn-danger" ng-click="refershdata()">
                           <i class="fa fa-refresh"></i>
                              </button> -->
                             </div>
										
								</div>
										
									</div>
								</td>
								
								<td ng-show="false">
									<div class="row" >
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="remarksOpr{{trIndex}}" id="remarksOpr{{trIndex}}"  ng-model="rowOpr.remarksOpr" />
										</div>
									</div>
								</td>
								
							</tr>
							<!-- disbursementAccount.indiaPort -->
							<tr ng-show="disbursementAccount.indiaPort">

								<td><label class="i-checks m-b-none"> <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-false-value="'N'" ng-true-value="'Y'" name="chkIndTax"
											id="chkIndTaxOpr" ng-model="rowOpr.chkIndTaxOpr | number:2"
											ng-click="chkIndTaxOpr(rowOpr)"> <i></i></label></td>
		
								<td colspan="1" ng-if="!isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">Ser.Tax-14% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												id="serviceTaxOpr{{trIndex}}" ng-model="rowOpr.serviceTaxOpr | number:2"
												name="serviceTaxOpr" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Service Tax)'}}" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Swachh.Tax -0.5
											% </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="swachhBharatTaxOpr{{trIndex}}"
												ng-model="rowOpr.swachhBharatTaxOpr | number:2"
												name="swachhBharatTaxOpr{{trIndex}}" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Krishi.Tax-0.5%
										</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="krishiKalyanTaxOpr{{trIndex}}"
												ng-model="rowOpr.krishiKalyanTaxOpr | number:2"
												name="krishiKalyanTaxOpr{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								<td ng-if="isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Is Inter-State  </label>
										<div class="col-md-3">
											<label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked" name="isInterStateOpr"
											ng-model="rowOpr.isInterStateOpr | number:2" ng-click="chkIndTaxOpr(row)" ng-disabled="rowOpr.statusOpr=='A'"> <i></i></label>
										</div>
									</div>			
								</td>
								<td colspan="2" ng-if="isGST && rowOpr.isInterStateOpr">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.iGSTOpr"
												name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && rowOpr.isInterStateOpr"></td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> SGST - 9%
											 </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.sGSTOpr"
												name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> CGST - 9%
										</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.cGSTOpr | number:2"
												name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" />
										</div>
									</div>
								</td>
								<td></td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTaxOpr{{trIndex}}" ng-model="rowOpr.tcTaxOpr | number:2"
											name="tcTaxOpr{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTaxOpr{{trIndex}}" ng-model="rowOpr.bcTaxOpr | number:2"
											name="bcTaxOpr{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
							</tr>
						</tbody>
						
						<!-- ADDED BY SUGAND - DA RELATED CHANGES -->
							<tbody>
							
							<!-- PORT TOTAL -->
							
								<tr>
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								
		<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-13 control-label" >Terminal Total </label>
												
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="terminaltcWOT | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="terminalbcWOT | number:2" readonly
									name="BC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="terminaltcWOTAsp | number:2" readonly
									name="TC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="terminalbcWOTAsp | number:2" readonly
									name="BC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
							
							
							
							<!-- GST -->
							
							<tr ng-if="disbursementAccount.indiaPort">
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								
		<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<label ng-if="disbursementAccount.indiaPort" class="col-md-13 control-label" >GST Total</label>												
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="terminaltcTax | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="terminalbcTax | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="	terminaltcTaxAsp | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="terminalbcTaxAsp | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
							
							
							
							<!-- TOTAL WITH GST -->
							
							<tr ng-if="disbursementAccount.indiaPort">
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								
		<td>	
		
		
									<div class="row">
										<div class="col-xs-17">
											<label ng-if="disbursementAccount.indiaPort" class="col-md-13 control-label" >Terminal Total with GST </label>
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalActualTerminalTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalActualTerminalBCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalTerminalTCAmount | number:2" readonly
									name="TC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalTerminalBCAmount | number:2" readonly
									name="BC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
							</tbody>
							
							<th style="background-color:lightblue;text-align: center;" colspan="14">OTHER CHARGES</th>
						
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables"
							ng-controller="tableCtrl">
							<tr ng-if="row.expenseType =='EC001' && row.chargeExpType =='OTHER EXPENSES'">
							
							<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqId{{trIndex}}" name="dtlSeqId{{trIndex}}"
												data-ng-model="row.dtlSeqId" disabled />
											<!-- ng-disabled="row.status=='A'" -->
										</div>
									</div>
								</td>

								<td><selectivity list="expenseTypeList"
										property="row.expenseType" id="expenseType{{trIndex}}"
										object="tempDropDownObj" disabled="true">
									ng-model="row.expenseType" name ="expenseType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense Type)'}}" form-name = "disbursementAccountForm"></selectivity></td>

								<td><selectivity list="expenseList" property="row.expense"
										ng-if="isExpSel" id="expense{{trIndex}}"
										object="tempDropDownObj" disabled="true">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity> <input
									type="text" class="form-control input-sm" ng-if="isExpText"
									id="refId{{trIndex}}" name="refId{{trIndex}}"
									data-ng-model="row.expense" disabled /></td>
									
								<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="refId{{trIndex}}" name="refId{{trIndex}}"
												data-ng-model="row.refId" disabled/><!-- ng-disabled="row.status=='A'" -->
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											&nbsp;&nbsp;{{row.currency}}
											<!--      <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" form-name = "disbursementAccountForm"></selectivity> -->
										</div>
									</div>
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"
												ng-keyup="amountCalculationexchange(row.exchangeRate,trIndex,row)"
												ng-blur="amountCalculationexchangeVal(row.exchangeRate,trIndex,row)"
												form-name="disbursementAccountForm"
												name="exchangeRate{{trIndex}}"
												ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}" disabled><!-- ng-disabled="row.status=='A'" -->
										</div>
									</div>
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmount{{trIndex}}" ng-model="row.actualtcAmount | number:2"
												name="tcAmount{{trIndex}}" 
												ng-keyup="actualamountCalculationTCTable(row.actualtcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}" disabled>
										</div>
									</div>
								</td> 
								 <td >
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmount{{trIndex}}" ng-model="row.actualbcAmount | number:2"
												name="actualbcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationBCTable(row.actualbcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}" disabled>
										</div>
									</div>
								</td> 
								
								
								<td class="width_5" ng-show="false">
									<div class="row">
										<div class="col-xs-12">
											<label class="i-checks m-b-none"> <input type="checkbox"
										   ng-click="setBalanceAmt(objTranslationItem)" 
											ng-model="row.allocType" id="allocType{{trIndex}}"><i></i></label>
										</div>
									</div>
								</td>
								
								
								
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmount{{trIndex}}" ng-model="row.tcAmount | number:2"
												name="tcAmount{{trIndex}}" disabled
												ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" readOnly>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-10">
											<input type="text" class="form-control input-sm text-right"
												id="bcAmount{{trIndex}}" ng-model="row.bcAmount | number:2"
												name="bcAmount{{trIndex}}" disabled
												ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" readOnly>
										</div>
										
										<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" ng-if="row.expense=='ED038'">
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="chargesInfo(row)"
												data-toggle="tooltip" data-original-title="Info" tooltip></i>
										</div>
										
										
									<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" ng-if="row.expenseType=='EC001' && row.tcAmount > 0">
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="exportPortTariff()"
												data-toggle="tooltip" data-original-title="Port Tariff Details" tooltip></i>
 											 <a id="tbPortExcelExport" style="display: none" href={{disbursementAccount.filePath}} download={{disbursementAccount.fileName}}></a>
 											<!-- <a id="tbPortExcelExport" style="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a> -->
										</div>
										
									</div>
								</td>
								
								<td ng-show="false">
									<div class="row" >
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="remarks{{trIndex}}" id="remarks{{trIndex}}"  ng-model="row.remarks" />
										</div>
									</div>
								</td>
							</tr>
							
							<!-- disbursementAccount.indiaPort -->
							<tr ng-show="disbursementAccount.indiaPort" ng-if= "row.expenseType =='EC001' && row.chargeExpType =='OTHER EXPENSES' && row.tcTax>0">

								<!--<td> <label class="i-checks m-b-none"> <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-false-value="'N'" ng-true-value="'Y'" name="chkIndTax"
											id="chkIndTax" ng-model="row.chkIndTax"
											ng-click="chkIndTax(row)"> <i></i></label></td> -->
		
								<td colspan="1" ng-if="!isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">Ser.Tax-14% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												id="serviceTax{{trIndex}}" ng-model="row.serviceTax | number:2"
												name="serviceTax" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Service Tax)'}}" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Swachh.Tax -0.5
											% </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="swachhBharatTax{{trIndex}}"
												ng-model="row.swachhBharatTax | number:2"
												name="swachhBharatTax{{trIndex}}" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Krishi.Tax-0.5%
										</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="krishiKalyanTax{{trIndex}}"
												ng-model="row.krishiKalyanTax | number:2"
												name="krishiKalyanTax{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								
								<td ng-if="isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Tax  </label>
										<div class="col-md-3">
											<!-- <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked" name="isInterState"
											ng-model="row.isInterState" ng-click="chkIndTax(row)" ng-disabled="row.status=='A'"> <i></i></label> -->
										</div>
									</div>			
								</td>
							<!-- 	<td colspan="2" ng-if="isGST && row.isInterState">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST"
												name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<td colspan="2" ng-if="isGST && row.isInterState"></td>
							   
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> 
											 </label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST"
												name="sGST" ng-disabled="true" /> -->
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> 
										</label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST"
												name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
								<!-- <td></td> -->
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTax | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTax | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
							</tr>
						</tbody>	
						
						<!-- ADDED BY SUGAND - DA RELATED CHANGES -->
							<tbody>
							
							<!-- PORT TOTAL -->
							
								<tr>
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								
		<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-13 control-label" >Other Total </label>
												
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="othertcWOT | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="otherbcWOT | number:2" readonly
									name="BC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="othertcWOTAsp | number:2" readonly
									name="TC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="otherbcWOTAsp | number:2" readonly
									name="BC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
							
							
							
							<!-- GST -->
							
							<tr ng-if="disbursementAccount.indiaPort">
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								
		<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<label ng-if="disbursementAccount.indiaPort" class="col-md-13 control-label" >GST Total</label>
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="othertcTax | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="otherbcTax | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="othertcTaxAsp | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="otherbcTaxAsp | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
							
							
							
							<!-- TOTAL WITH GST -->
							
							<tr ng-if="disbursementAccount.indiaPort">
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								
		<td>	
		
		
									<div class="row">
										<div class="col-xs-17">
											<label ng-if="disbursementAccount.indiaPort" class="col-md-13 control-label" >Other Total with GST </label>
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalActualOtherTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalActualOtherBCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalOtherTCAmount | number:2" readonly
									name="TC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalOtherBCAmount | number:2" readonly
									name="BC Sub Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
							</tbody>
							
							<!-- END -->
						
					</table>
					
					 <div class="col-md-12">
					<!-- <div class="form-group" ng-if="disbursementAccount.companyCode!='C0001'" >
									<label class="col-md-5 control-label">Total </label>
									
									<div class="col-md-1" style="margin-left:84px">
										
									</div>
									<div class="col-md-1" style="margin-left:12px">
										
									</div>
									
									<div class="col-md-1" style="margin-left:96px">
										<input type="text" class="form-control input-sm text-right" style="width:192px"
											ng-model="disbursementAccount.totalTCAmount" readonly
											name="TC Total" placeholder="0.0">
									</div>
									<div class="col-md-1" style="margin-left:78px">
										<input type="text" class="form-control input-sm text-right" style="width:192px"
											ng-model="disbursementAccount.totalBCAmount" readonly
											name="BC Total" placeholder="0.0">
									</div>
				  </div> -->
				  				</div>	
				  				
				  				<div class="col-md-12" ng-if="gststatus">
						<div class="form-group">
							<label class="col-md-7 control-label">GST </label>

							<div class="col-md-1" style="margin-left: 41px">
								<input type="text" class="form-control input-sm text-right"
									style="width: 131px" ng-model="disbursementAccount.gstActual"
									ng-keyup="tcToBcHdrAmtCalculation(disbursementAccount.gstActual)"
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" style="margin-left: 18px">
								<input type="text" class="form-control input-sm text-right"
									style="width: 131px"
									ng-blur="bcToTcHdrAmtCalculation(disbursementAccount.gstlocalActual)"
									ng-model="disbursementAccount.gstlocalActual" name="BC Total"
									placeholder="0.0">
							</div>

							<div class="col-md-1" style="margin-left: 17px">
								<input type="text" class="form-control input-sm text-right"
									style="width: 131px" ng-model="disbursementAccount.gst| number:2"
									readonly name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" style="margin-left: 16px">
								<input type="text" class="form-control input-sm text-right"
									style="width: 131px" ng-model="disbursementAccount.gstlocal| number:2"
									readonly name="BC Total" placeholder="0.0">
							</div>
						</div>

					</div>
				  
				  <!-- <div class="col-md-12">
						<div class="form-group"
							>
							<label class="col-md-7 control-label" style="margin-left: 36px;">Sub Total </label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px"
									ng-model="disbursementAccount.totalActualTCAmount| number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;margin-left: 14px;"
									ng-model="disbursementAccount.totalActualBCAmount| number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;margin-left: 29px;"
									ng-model="disbursementAccount.totalTCAmount| number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 108px;margin-left: 42px;"
									ng-model="disbursementAccount.totalBCAmount| number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>
						</div>

					</div> -->
								
								
								
								<!-- <table class="table table-striped b-t b-light">
						<thead>
						
						
						
						<tr>
						
						<th colspan=7> </th>
					
						<th colspan=2 class="text-center">  As Per System </th>
						
						</tr>
						
							<tr ng-if="disbursementAccount.companyCode =='C0001'" >
						
						<th colspan=5> </th>
						<th colspan=2 class="text-center" > Approved</th>
						<th colspan=1> </th>
						<th colspan=2 class="text-center">Estimate  </th>
						<th colspan=2 class="text-center"> </th>
						
						</tr>
						
							<tr>
								<th colspan=1 class="width_1"></th>
								<th colspan=1  class="width_1 text-center">SI.No</th>
								<th colspan=1 class="width_13 text-center">Operation Expense Type<span
									style="color: red;">*</span></label></th>
								<th colspan=1 class="width_13 text-center">Expense<span
									style="color: red;">*</span></label></th>
								<th colspan=1  class="width_13 text-center">Company<span style="color: red;">*</span></label></th>
								<th colspan=1  class="width_13 text-center">Account Name<span style="color: red;">*</span></label></th>
								<th colspan=1  class="width_10 text-center">Sub Account Code</th>
								<th colspan=1  class="width_10 text-center">Short Details<span style="color: red;">*</span></label></th>
								<th colspan=1 class="width_8 text-center" >Party Name</th>
								<th colspan=1 class=" width_8 text-center">Currency</label></th>
								<th colspan=1 class=" width_6 text-center">Rate<span
									style="color: red;">*</span></label></th>
									
								
									
									
									
								
							   <th colspan=1 class="width_8 text-center"  >TC Amt<span	
									style="color: red;">*</span></th>
							   <th colspan=1 class="width_8 text-center" >BC Amt<span	
									style="color: red;">*</span></th>
									
								<th colspan=1 class="width_5 text-center" ng-show="false">Partial Alloc.</th>
									
									
								<th colspan=1 class="width_8 text-center">TC Amt<span	
									style="color: red;">*</span></label></th>
								<th colspan=1 class="width_8 text-center">BC Amt<span
									style="color: red;">*</span></label></th>
								{{companyCurrency}}
								
								
								<th colspan=1 class="width_8 text-center" ng-show="false">Remarks</th>
								{{companyCurrency}}
								
								
								 <th  colspan=1 class="width_1"></th>
							</tr>
						</thead>
						<tbody
							ng-repeat="(trIndex, rowOpr) in disbursementAccount.operationtables"
							ng-controller="tableCtrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="rowOpr.select" ng-disabled="rowOpr.statusOpr=='A'"><i></i></label></td>
								  <td><label class="m-b-none" ng-model="row.siNo">{{row.siNo}}</label></td>
								<td>
          <selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
         </td>
								<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqIdOpr{{trIndex}}" name="dtlSeqIdOpr{{trIndex}}"
												data-ng-model="row.dtlSeqIdOpr" disabled/>ng-disabled="rowOpr.statusOpr=='A'"
										</div>
									</div>
								</td>
								<td><selectivity list="OperationexpenseTypeList"
										property="rowOpr.expenseTypeOpr" id="expenseTypeOpr{{trIndex}}"
										object="tempDropDownObj" disabled="true">
									ng-model="row.expenseType" name ="expenseType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense Type)'}}" form-name = "disbursementAccountForm"></selectivity></td>
								
								
								<td><selectivity list="expenseListOpr" property="rowOpr.expenseOpr"
									id="expenseOpr{{trIndex}}"
										
										disabled="rowOpr.isDisabled || rowOpr.statusOpr=='A'">
									ng-model="rowOpr.expenseOpr" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity> </td>
								
								
								
								<td><selectivity list="expenseListOpr" property="rowOpr.expenseOpr" ng-if="isExpSel" 
										id="expenseOpr{{trIndex}}" object="tempDropDownObj"
										disabled="true">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity>
									
									<input type="text" class="form-control input-sm"   ng-if="isExpTextOpr" 
												id="refIdOpr{{trIndex}}" name="refIdOpr{{trIndex}}"
												data-ng-model="rowOpr.expenseOpr" disabled/>
									
									
									
									</td>
								<td>
              <selectivity list="companyList" property="row.companyCode" id="companyCode{{trIndex}}"
              ng-model="row.companyCode" name ="companyCode{{trIndex}}" validation="required"
              friendly-name="{{ 'Row' + $index + '(Company)'}}" form-name = "disbursementAccountForm"></selectivity>
             </td>
								<td>
              <selectivity list="accountList" property="row.accountHeadCode" id="accountHeadCode{{trIndex}}" object="account"
              ng-model="row.accountHeadCode" name ="accountHeadCode{{trIndex}}" validation="required"
              friendly-name="{{ 'Row' + $index + '(Account Head)'}}" form-name = "disbursementAccountForm"></selectivity>
             </td>
								<td>
              <selectivity list="row.subAccountCodeList" property="row.subAccountCode" id="subAccountCode{{trIndex}}" object="subAccount" disabled = "!row.isSubAccountCode"></selectivity>
             </td>
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" maxlength="200"
												id="invoiceNo{{trIndex}}" name="invoiceNo{{trIndex}}"
												data-ng-model="row.invoiceNo" ng-disabled="row.status=='A'"/>
										</div>
									</div>
								</td>
								<td class="width_10"  >
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="refIdOpr{{trIndex}}" name="refIdOpr{{trIndex}}"
												data-ng-model="rowOpr.refIdOpr" disabled/>ng-disabled="rowOpr.status=='A'"
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											&nbsp;&nbsp;{{rowOpr.currencyOpr}}
											     <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" form-name = "disbursementAccountForm"></selectivity>
										</div>
									</div>
								</td>
								
							
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="exchangeRateOpr{{trIndex}}" ng-model="rowOpr.exchangeRateOpr"
												ng-keyup="amountCalculationexchangeOpr(rowOpr.exchangeRateOpr,trIndex,rowOpr)"
												ng-blur="amountCalculationexchangeValOpr(rowOpr.exchangeRateOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												name="exchangeRateOpr{{trIndexOpr}}"
												ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}" disabled>ng-disabled="rowOpr.status=='A'"
										</div>
									</div>
								</td>
								
						
								
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmountOpr{{trIndex}}" ng-model="rowOpr.actualtcAmountOpr"
												name="tcAmount{{trIndex}}" 
												ng-keyup="actualamountCalculationTCTable(rowOpr.actualtcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}" disabled>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmountOpr{{trIndex}}" ng-model="rowOpr.actualbcAmountOpr"
												name="actualbcAmountOpr{{trIndex}}"
												ng-keyup="actualamountCalculationBCTableOpr(rowOpr.actualbcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}" disabled>
										</div>
									</div>
								</td>
								
								
								<td class="width_5" ng-show="false">
									<div class="row">
										<div class="col-xs-12">
											<label class="i-checks m-b-none"> <input type="checkbox"
										   ng-click="setBalanceAmt(objTranslationItem)" 
											ng-model="rowOpr.allocType" id="allocType{{trIndex}}"><i></i></label>
										</div>
									</div>
								</td>
								
								
								
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmountOpr{{trIndex}}" ng-model="rowOpr.tcAmountOpr"
												name="tcAmountOpr{{trIndex}}" disabled
												ng-keyup="amountCalculationTCTable(rowOpr.tcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" readOnly>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="bcAmountOpr{{trIndex}}" ng-model="rowOpr.bcAmountOpr"
												name="bcAmountOpr{{trIndex}}" disabled
												ng-keyup="amountCalculationBCTableOpr(rowOpr.bcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" readOnly>
										</div>
									</div>
								</td>
								
								<td ng-show="false">
									<div class="row" >
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" name="remarksOpr{{trIndex}}" id="remarksOpr{{trIndex}}"  ng-model="rowOpr.remarksOpr" />
										</div>
									</div>
								</td>
								
							</tr>
							disbursementAccount.indiaPort
							<tr ng-show="disbursementAccount.indiaPort">

								<td><label class="i-checks m-b-none"> <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-false-value="'N'" ng-true-value="'Y'" name="chkIndTax"
											id="chkIndTaxOpr" ng-model="rowOpr.chkIndTaxOpr"
											ng-click="chkIndTaxOpr(rowOpr)"> <i></i></label></td>
		
								<td colspan="1" ng-if="!isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">Ser.Tax-14% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												id="serviceTaxOpr{{trIndex}}" ng-model="rowOpr.serviceTaxOpr"
												name="serviceTaxOpr" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Service Tax)'}}" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Swachh.Tax -0.5
											% </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="swachhBharatTaxOpr{{trIndex}}"
												ng-model="rowOpr.swachhBharatTaxOpr"
												name="swachhBharatTaxOpr{{trIndex}}" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Krishi.Tax-0.5%
										</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="krishiKalyanTaxOpr{{trIndex}}"
												ng-model="rowOpr.krishiKalyanTaxOpr"
												name="krishiKalyanTaxOpr{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								<td ng-if="isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Is Inter-State  </label>
										<div class="col-md-3">
											<label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked" name="isInterStateOpr"
											ng-model="rowOpr.isInterStateOpr" ng-click="chkIndTaxOpr(row)" ng-disabled="rowOpr.statusOpr=='A'"> <i></i></label>
										</div>
									</div>			
								</td>
								<td colspan="2" ng-if="isGST && rowOpr.isInterStateOpr">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.iGSTOpr"
												name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && rowOpr.isInterStateOpr"></td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> SGST - 9%
											 </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.sGSTOpr"
												name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> CGST - 9%
										</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.cGSTOpr"
												name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" />
										</div>
									</div>
								</td>
								<td></td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTaxOpr{{trIndex}}" ng-model="rowOpr.tcTaxOpr"
											name="tcTaxOpr{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTaxOpr{{trIndex}}" ng-model="rowOpr.bcTaxOpr"
											name="bcTaxOpr{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
							</tr>
						</tbody>
					</table>
					
				<div class="col-md-12">
						<div class="form-group">
							<label class="col-md-7 control-label" style="margin-left: 36px;">Sub Total </label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px"
									ng-model="disbursementAccount.totalActualTCAmountOpr| number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;margin-left: 14px;"
									ng-model="disbursementAccount.totalActualBCAmountOpr| number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;margin-left: 29px;"
									ng-model="disbursementAccount.totalTCAmountOpr| number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 108px;margin-left: 42px;"
									ng-model="disbursementAccount.totalBCAmountOpr| number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>
						</div>

					</div> -->
								
							
								<div class="col-md-12">
						<div class="form-group">
							<label class="col-md-7 control-label" style="margin-left: 36px;"><B>GRAND TOTAL</B>
							</label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px"
									ng-model="disbursementAccount.grandtotalActualTCAmount| number:2"
									readonly name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;margin-left: 14px;"
									ng-model="disbursementAccount.grandtotalActualBCAmount| number:2"
									readonly name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 107px;margin-left: 29px;"
									ng-model="disbursementAccount.grandtotalTCAmount| number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 108px;margin-left: 42px;"
									ng-model="disbursementAccount.grandtotalBCAmount| number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>
						</div>

					</div>
								
								
					<div class="col-md-4">
						<table class="table table-striped b-t b-light">
							<tbody>
								<tr>
									<td>
										<div class="row">
											<div class="col-xs-12"></div>
										</div>
									</td>
									<td>
										<div class="row">
											<label class="col-md-6 control-label bold">20'S </label>
										</div>
									</td>
									<td>
										<div class="row">
											<label class="col-md-6 control-label bold">40'S </label>
										</div>
									</td>
								</tr>
								<tr>
									<td>
										<div class="row">
											<div class="col-xs-12">INBOUND LADEN</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<input type="text" class="form-control input-sm text-right"
													id="inboundladen" readonly
													ng-model="disbursementAccount.inBoundLaden"
													name="inBoundLaden">
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<input type="text" class="form-control input-sm text-right"
													id="inBoundLaden40" readonly
													ng-model="disbursementAccount.inBoundLaden40"
													name="inBoundLaden40">
											</div>
										</div>
									</td>
								</tr>
								<tr>
									<td>
										<div class="row">
											<div class="col-xs-12">INBOUND EMPTY</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<input type="text" class="form-control input-sm text-right"
													id="inboundempty" readonly
													ng-model="disbursementAccount.inBoundEmpty"
													name="inBoundEmpty">
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<input type="text" class="form-control input-sm text-right"
													id="inboundempty40" readonly
													ng-model="disbursementAccount.inBoundEmpty40"
													name="inBoundEmpty40">
											</div>
										</div>
									</td>
								</tr>
								<tr>
									<td>
										<div class="row">
											<div class="col-xs-12">OUTBOUND LADEN</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<input type="text" class="form-control input-sm text-right"
													id="outboundladen" readonly
													ng-model="disbursementAccount.outBoundLaden"
													name="outBoundLaden">
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<input type="text" class="form-control input-sm text-right"
													id="outboundladen40" readonly
													ng-model="disbursementAccount.outBoundLaden40"
													name="outBoundLaden40">
											</div>
										</div>
									</td>
								</tr>
								<tr>
									<td>
										<div class="row">
											<div class="col-xs-12">OUTBOUND EMPTY</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<input type="text" class="form-control input-sm text-right"
													id="outboundempty" readonly
													ng-model="disbursementAccount.outBoundEmpty"
													name="outBoundEmpty">
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<input type="text" class="form-control input-sm text-right"
													id="outboundempty40" readonly
													ng-model="disbursementAccount.outBoundEmpty40"
													name="outBoundEmpty40">
											</div>
										</div>
									</td>
								</tr>
							</tbody>
						</table>
					</div>
				
				</div>
				<br>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<span>
								<button class="btn btn-success" type="button"
									data-ng-click="approveProAllocation(disbursementAccount)">Approve</button>
							</span> <span>
								<button class="btn btn-danger" type="button"
									data-ng-click="rejectAllocation(disbursementAccount)"
									>Reject</button>
							</span>  <span>
							<security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary" ng-click="exportExcel()">
							<a id="disAcctExport" stype="display:none"
						href="filePath/DisbursementAccounting.xlsx"
						download="DisbursementAccounting_{{disbursementAccount.disbursemnetCode}}_{{disbursementAccount.voyageNo}}.xlsx"></a>
								Export Excel</button>
					</security:authorize>
							</span>  <span>
								<button class="btn btn-danger" type="button" ng-click="cancel()">Cancel</button>
						
							</span>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

<script type="text/ng-template" id="chargesInfo">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Break up </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th></th>
        <th class="text-right">Containers Count</th>
        <th class="text-right">RATE PER BOX / TUES</th>
		<th class="text-right">TOTAL</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>EMPTY IMPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>20'</td>
		<td align="right">{{charges.mty_import20}}</td> 
		<td align="right">{{charges.mty_imports_rate}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
		<td>40'</td>
		<td align="right">{{charges.mty_import40}}</td>
		<td align="right">{{charges.mty_imports_rate40}}</td>
		<td align="right">{{charges.total_mty_import40}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>EMPTY EXPORT</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>20'</td>
		<td align="right">{{charges.mty_export20}}</td>
		<td align="right">{{charges.mty_exports_rate}}</td>
		<td align="right">{{charges.total_mty_export20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>40'</td>
		<td align="right">{{charges.mty_export40}}</td>
		<td align="right">{{charges.mty_exports_rate40}}</td>
		<td align="right">{{charges.total_mty_export40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>LADEN IMPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>20'</td>
		<td align="right">{{charges.laden_import20}}</td>
		<td align="right">{{charges.laden_imports_rate}}</td>
		<td align="right">{{charges.total_laden_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>40'</td>
		<td align="right">{{charges.laden_import40}}</td>
		<td align="right">{{charges.laden_imports_rate40}}</td>
		<td align="right">{{charges.total_laden_import40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>LADEN EXPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>20'</td>
		<td align="right">{{charges.laden_exports20}}</td>
		<td align="right">{{charges.laden_exports_rate}}</td>
		<td align="right">{{charges.total_laden_exports20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>40'</td>
		<td align="right">{{charges.laden_exports40}}</td>
		<td align="right">{{charges.laden_exports_rate40}}</td>
		<td align="right">{{charges.total_laden_exports40}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>LADEN EXPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>20'</td>
		<td align="right">{{charges.laden_exports20}}</td>
		<td align="right">{{charges.laden_exports_rate20}}</td>
		<td align="right">{{charges.total_laden_exports20}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>40'</td>
		<td align="right">{{charges.laden_exports40}}</td>
		<td align="right">{{charges.laden_exports_rate40}}</td>
		<td align="right">{{charges.total_laden_exports40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>TS_EMPTY IMPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>20'</td>
		<td align="right">{{charges.tsmtyImports20}}</td> 
		<td align="right">{{charges.tsemptyImportRates}}</td>
		<td align="right">{{charges.tstotalmtyimp20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
		<td>40'</td>
		<td align="right">{{charges.tsmtyImports40}}</td>
		<td align="right">{{charges.tsemptyImport40Rates}}</td>
		<td align="right">{{charges.tstotalmtyimp40}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>TS_EMPTY EXPORT</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>20'</td>
		<td align="right">{{charges.tsmtyExports20}}</td>
		<td align="right">{{charges.tsemptyExportRates}}</td>
		<td align="right">{{charges.tstotalmtyexp20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>40'</td>
		<td align="right">{{charges.tsmtyExports40}}</td>
		<td align="right">{{charges.tsemptyExport40Rates}}</td>
		<td align="right">{{charges.tstotalmtyexp40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>TS_LADEN IMPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>20'</td>
		<td align="right">{{charges.tsladenImports20}}</td>
		<td align="right">{{charges.tsladenImportRates}}</td>
		<td align="right">{{charges.tstotalladimp20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>40'</td>
		<td align="right">{{charges.tsladenImports40}}</td>
		<td align="right">{{charges.tsladenImport40Rates}}</td>
		<td align="right">{{charges.tstotalladimp40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>TS_LADEN EXPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>20'</td>
		<td align="right">{{charges.tsexportLaden20}}</td>
		<td align="right">{{charges.tsladenExportRates}}</td>
		<td align="right">{{charges.tstotalladexp20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>40'</td>
		<td align="right">{{charges.tsexportLaden40}}</td>
		<td align="right">{{charges.tsladenExport40Rates}}</td>
		<td align="right">{{charges.tstotalladexp40}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="boxcommission"  disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="tsThc">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Charges Info </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>Container Type</th>
		<th>Load/Discharge</th>
        <th>Quantity</th>
		<th>Rate</th>
		<th>Amount</th>
		<th>GST</th>
		<th>Total</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td>{{charges.containerType}}</td>
		<td>{{charges.loadType}}</td>
		<td>{{charges.qty}}</td>
		<td>{{charges.rate}}</td>
		<td>{{charges.amount}}</td>
		<td>{{charges.gst}}</td>
		<td>{{charges.totalAmount | number:2}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" class="form-control input-sm" ng-model="estTotal | number:2" disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="thcCost">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Break up </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
		<tr ng-if="port == 'PSA'">
		<th></th>
        <th class="text-center" colspan="3">Regular</th>
		<th class="text-center" colspan="3">Transhipment</th>
		<th></th>
		<th></th>
       </tr>
       <tr>
        <th>Container Type</th>
        <th>Cost</th>
        <th>Export</th>
		<th>Import</th>
		<th ng-if="port == 'PSA'">Cost</th>
        <th ng-if="port == 'PSA'">Export</th>
		<th ng-if="port == 'PSA'">Import</th>
		<th>Total No of Containers</th>
		<th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>M20</td>
		<td align="right">{{charges.m20C}}</td>
		<td align="right">{{charges.m20E}}</td>
		<td align="right">{{charges.m20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.m20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m20Its}}</td>

		<td align="right">{{charges.m20T}}</td>
		<td align="right">{{charges.m20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>M40</td>
		<td align="right">{{charges.m40C}}</td>
		<td align="right">{{charges.m40E}}</td>
		<td align="right">{{charges.m40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.m40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m40Its}}</td>

		<td align="right">{{charges.m40T}}</td>
		<td align="right">{{charges.m40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>M45</td>
		<td align="right">{{charges.m45C}}</td>
		<td align="right">{{charges.m45E}}</td>
		<td align="right">{{charges.m45I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.m45Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m45Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m45Its}}</td>

		<td align="right">{{charges.m45T}}</td>
		<td align="right">{{charges.m45A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>D20</td>
		<td align="right">{{charges.d20C}}</td>
		<td align="right">{{charges.d20E}}</td>
		<td align="right">{{charges.d20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.d20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d20Its}}</td>

		<td align="right">{{charges.d20T}}</td>
		<td align="right">{{charges.d20A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>D40</td>
		<td align="right">{{charges.d40C}}</td>
		<td align="right">{{charges.d40E}}</td>
		<td align="right">{{charges.d40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.d40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d40Its}}</td>

		<td align="right">{{charges.d40T}}</td>
		<td align="right">{{charges.d40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>D45</td>
		<td align="right">{{charges.d45C}}</td>
		<td align="right">{{charges.d45E}}</td>
		<td align="right">{{charges.d45I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.d45Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d45Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d45Its}}</td>

		<td align="right">{{charges.d45T}}</td>
		<td align="right">{{charges.d45A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>R20</td>
		<td align="right">{{charges.r20C}}</td>
		<td align="right">{{charges.r20E}}</td>
		<td align="right">{{charges.r20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.r20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r20Its}}</td>

		<td align="right">{{charges.r20T}}</td>
		<td align="right">{{charges.r20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>R40</td>
		<td align="right">{{charges.r40C}}</td>
		<td align="right">{{charges.r40E}}</td>
		<td align="right">{{charges.r40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.r40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r40Its}}</td>

		<td align="right">{{charges.r40T}}</td>
		<td align="right">{{charges.r40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>OOG20</td>
		<td align="right">{{charges.oog20C}}</td>
		<td align="right">{{charges.oog20E}}</td>
		<td align="right">{{charges.oog20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oog20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog20Its}}</td>

		<td align="right">{{charges.oog20T}}</td>
		<td align="right">{{charges.oog20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>OOG40</td>
		<td align="right">{{charges.oog40C}}</td>
		<td align="right">{{charges.oog40E}}</td>
		<td align="right">{{charges.oog40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oog40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog40Its}}</td>

		<td align="right">{{charges.oog40T}}</td>
		<td align="right">{{charges.oog40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>RI20</td>
		<td align="right">{{charges.ri20C}}</td>
		<td align="right">{{charges.ri20E}}</td>
		<td align="right">{{charges.ri20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.ri20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri20Its}}</td>

		<td align="right">{{charges.ri20T}}</td>
		<td align="right">{{charges.ri20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>RI40</td>
		<td align="right">{{charges.ri40C}}</td>
		<td align="right">{{charges.ri40E}}</td>
		<td align="right">{{charges.ri40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.ri40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri40Its}}</td>

		<td align="right">{{charges.ri40T}}</td>
		<td align="right">{{charges.ri40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>MH40</td>
		<td align="right">{{charges.mh40C}}</td>
		<td align="right">{{charges.mh40E}}</td>
		<td align="right">{{charges.mh40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.mh40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mh40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mh40Its}}</td>

		<td align="right">{{charges.mh40T}}</td>
		<td align="right">{{charges.mh40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>DH40</td>
		<td align="right">{{charges.dh40C}}</td>
		<td align="right">{{charges.dh40E}}</td>
		<td align="right">{{charges.dh40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.dh40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.dh40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.dh40Its}}</td>

		<td align="right">{{charges.dh40T}}</td>
		<td align="right">{{charges.dh40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>RH40</td>
		<td align="right">{{charges.rh40C}}</td>
		<td align="right">{{charges.rh40E}}</td>
		<td align="right">{{charges.rh40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.rh40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.rh40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.rh40Its}}</td>

		<td align="right">{{charges.rh40T}}</td>
		<td align="right">{{charges.rh40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>DI20</td>
		<td align="right">{{charges.di20C}}</td>
		<td align="right">{{charges.di20E}}</td>
		<td align="right">{{charges.di20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.di20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di20Its}}</td>

		<td align="right">{{charges.di20T}}</td>
		<td align="right">{{charges.di20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>DI40</td>
		<td align="right">{{charges.di40C}}</td>
		<td align="right">{{charges.di40E}}</td>
		<td align="right">{{charges.di40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.di40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di40Its}}</td>

		<td align="right">{{charges.di40T}}</td>
		<td align="right">{{charges.di40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>IMCO 5.1 / 5.2 20</td>
		<td align="right">{{charges.imco20C}}</td>
		<td align="right">{{charges.imco20E}}</td>
		<td align="right">{{charges.imco20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.imco20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco20Its}}</td>

		<td align="right">{{charges.imco20T}}</td>
		<td align="right">{{charges.imco20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>IMCO 5.1 / 5.2 40</td>
		<td align="right">{{charges.imco40C}}</td>
		<td align="right">{{charges.imco40E}}</td>
		<td align="right">{{charges.imco40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.imco40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco40Its}}</td>

		<td align="right">{{charges.imco40T}}</td>
		<td align="right">{{charges.imco40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>MI20</td>
		<td align="right">{{charges.mi20C}}</td>
		<td align="right">{{charges.mi20E}}</td>
		<td align="right">{{charges.mi20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.mi20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi20Its}}</td>

		<td align="right">{{charges.mi20T}}</td>
		<td align="right">{{charges.mi20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>MI40</td>
		<td align="right">{{charges.mi40C}}</td>
		<td align="right">{{charges.mi40E}}</td>
		<td align="right">{{charges.mi40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.mi40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi40Its}}</td>

		<td align="right">{{charges.mi40T}}</td>
		<td align="right">{{charges.mi40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>OOGI20</td>
		<td align="right">{{charges.oogi20C}}</td>
		<td align="right">{{charges.oogi20E}}</td>
		<td align="right">{{charges.oogi20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oogi20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi20Its}}</td>

		<td align="right">{{charges.oogi20T}}</td>
		<td align="right">{{charges.oogi20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>OOGI40</td>
		<td align="right">{{charges.oogi40C}}</td>
		<td align="right">{{charges.oogi40E}}</td>
		<td align="right">{{charges.oogi40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oogi40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi40Its}}</td>

		<td align="right">{{charges.oogi40T}}</td>
		<td align="right">{{charges.oogi40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>FLEXI20</td>
		<td align="right">{{charges.flexi20C}}</td>
		<td align="right">{{charges.flexi20E}}</td>
		<td align="right">{{charges.flexi20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.flexi20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.flexi20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.flexi20Its}}</td>

		<td align="right">{{charges.flexi20T}}</td>
		<td align="right">{{charges.flexi20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>FLEXI40</td>
		<td align="right">{{charges.flexi40C}}</td>
		<td align="right">{{charges.flexi40E}}</td>
		<td align="right">{{charges.flexi40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.flexi40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.flexi40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.flexi40Its}}</td>

		<td align="right">{{charges.flexi40T}}</td>
		<td align="right">{{charges.flexi40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>General Mertic</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>

		<td align="right">{{charges.generalMertic}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>STEVEDORE</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>

		<td align="right">{{charges.stevedore}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>MUNTAJAT CARGO</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>

		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.muntajatCargoA}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total"  disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="agencyCrc">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>		<legend class="text-center" colspan="6" >{{head}}</legend>
</tr>
		<tr>
        <th></th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
		<th></th>
       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M20</td>
		<td align="right">{{charges.m20C}}</td>
		<td align="right">{{charges.m20R}}</td>	

		<td align="right">{{charges.m20CD}}</td>
		<td align="right">{{charges.m20RD}}</td>	
	
		<td align="right">{{charges.m20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M40</td>
		<td align="right">{{charges.m40C}}</td>
		<td align="right">{{charges.m40R}}</td>

		<td align="right">{{charges.m40CD}}</td>
		<td align="right">{{charges.m40RD}}</td>

		<td align="right">{{charges.m40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M45</td>
		<td align="right">{{charges.m45C}}</td>
		<td align="right">{{charges.m45R}}</td>

		<td align="right">{{charges.m45CD}}</td>
		<td align="right">{{charges.m45RD}}</td>

		<td align="right">{{charges.m45A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D20</td>
		<td align="right">{{charges.d20C}}</td>
		<td align="right">{{charges.d20R}}</td>

		<td align="right">{{charges.d20CD}}</td>
		<td align="right">{{charges.d20RD}}</td>

		<td align="right">{{charges.d20A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D40</td>
		<td align="right">{{charges.d40C}}</td>
		<td align="right">{{charges.d40R}}</td>

		<td align="right">{{charges.d40CD}}</td>
		<td align="right">{{charges.d40RD}}</td>

		<td align="right">{{charges.d40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D45</td>
		<td align="right">{{charges.d45C}}</td>
		<td align="right">{{charges.d45R}}</td>

		<td align="right">{{charges.d45CD}}</td>
		<td align="right">{{charges.d45RD}}</td>

		<td align="right">{{charges.d45A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">R20</td>
		<td align="right">{{charges.r20C}}</td>
		<td align="right">{{charges.r20R}}</td>

		<td align="right">{{charges.r20CD}}</td>
		<td align="right">{{charges.r20RD}}</td>

		<td align="right">{{charges.r20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">R40</td>
		<td align="right">{{charges.r40C}}</td>
		<td align="right">{{charges.r40R}}</td>

		<td align="right">{{charges.r40CD}}</td>
		<td align="right">{{charges.r40RD}}</td>

		<td align="right">{{charges.r40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">OOG20</td>
		<td align="right">{{charges.oog20C}}</td>
		<td align="right">{{charges.oog20R}}</td>

		<td align="right">{{charges.oog20CD}}</td>
		<td align="right">{{charges.oog20RD}}</td>

		<td align="right">{{charges.oog20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">OOG40</td>
		<td align="right">{{charges.oog40C}}</td>
		<td align="right">{{charges.oog40R}}</td>

		<td align="right">{{charges.oog40CD}}</td>
		<td align="right">{{charges.oog40RD}}</td>

		<td align="right">{{charges.oog40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">IMCO 20</td>
		<td align="right">{{charges.imco_20C}}</td>
		<td align="right">{{charges.imco_20R}}</td>

		<td align="right">{{charges.imco_20CD}}</td>
		<td align="right">{{charges.imco_20RD}}</td>

		<td align="right">{{charges.imco_20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">IMCO 40</td>
		<td align="right">{{charges.imco_40C}}</td>
		<td align="right">{{charges.imco_40R}}</td>

		<td align="right">{{charges.imco_40CD}}</td>
		<td align="right">{{charges.imco_40RD}}</td>

		<td align="right">{{charges.imco_40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">FLEXI 20</td>
		<td align="right">{{charges.flexi_20C}}</td>
		<td align="right">{{charges.flexi_20R}}</td>

		<td align="right">{{charges.flexi_20CD}}</td>
		<td align="right">{{charges.flexi_20RD}}</td>

		<td align="right">{{charges.flexi_20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">FLEXI 40</td>
		<td align="right">{{charges.flexi_40C}}</td>
		<td align="right">{{charges.flexi_40R}}</td>

		<td align="right">{{charges.flexi_40CD}}</td>
		<td align="right">{{charges.flexi_40RD}}</td>

		<td align="right">{{charges.flexi_40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">DI20</td>
		<td align="right">{{charges.di20C}}</td>
		<td align="right">{{charges.imco_20R}}</td>

		<td align="right">{{charges.di20CD}}</td>
		<td align="right">{{charges.imco_20RD}}</td>

		<td align="right">{{charges.di20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">DI40</td>
		<td align="right">{{charges.di40C}}</td>
		<td align="right">{{charges.imco_40R}}</td>

		<td align="right">{{charges.di40CD}}</td>
		<td align="right">{{charges.imco_40RD}}</td>

		<td align="right">{{charges.di40A}}</td>
       </tr>

      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total"  disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="tallySobbo">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>		<legend class="text-center" colspan="6" >{{head}}</legend>
</tr>
		<tr>
        <th></th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
		<th></th>
       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M20</td>
		<td align="right">{{charges.m20C}}</td>
		<td align="right">{{charges.m20R}}</td>	

		<td align="right">{{charges.m20CD}}</td>
		<td align="right">{{charges.m20RD}}</td>	
	
		<td align="right">{{charges.m20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M40</td>
		<td align="right">{{charges.m40C}}</td>
		<td align="right">{{charges.m40R}}</td>

		<td align="right">{{charges.m40CD}}</td>
		<td align="right">{{charges.m40RD}}</td>

		<td align="right">{{charges.m40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M45</td>
		<td align="right">{{charges.m45C}}</td>
		<td align="right">{{charges.m45R}}</td>

		<td align="right">{{charges.m45CD}}</td>
		<td align="right">{{charges.m45RD}}</td>

		<td align="right">{{charges.m45A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D20</td>
		<td align="right">{{charges.d20C}}</td>
		<td align="right">{{charges.d20R}}</td>

		<td align="right">{{charges.d20CD}}</td>
		<td align="right">{{charges.d20RD}}</td>

		<td align="right">{{charges.d20A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D40</td>
		<td align="right">{{charges.d40C}}</td>
		<td align="right">{{charges.d40R}}</td>

		<td align="right">{{charges.d40CD}}</td>
		<td align="right">{{charges.d40RD}}</td>

		<td align="right">{{charges.d40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D45</td>
		<td align="right">{{charges.d45C}}</td>
		<td align="right">{{charges.d45R}}</td>

		<td align="right">{{charges.d45CD}}</td>
		<td align="right">{{charges.d45RD}}</td>

		<td align="right">{{charges.d45A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">R20</td>
		<td align="right">{{charges.r20C}}</td>
		<td align="right">{{charges.r20R}}</td>

		<td align="right">{{charges.r20CD}}</td>
		<td align="right">{{charges.r20RD}}</td>

		<td align="right">{{charges.r20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">R40</td>
		<td align="right">{{charges.r40C}}</td>
		<td align="right">{{charges.r40R}}</td>

		<td align="right">{{charges.r40CD}}</td>
		<td align="right">{{charges.r40RD}}</td>

		<td align="right">{{charges.r40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">OOG20</td>
		<td align="right">{{charges.oog20C}}</td>
		<td align="right">{{charges.oog20R}}</td>

		<td align="right">{{charges.oog20CD}}</td>
		<td align="right">{{charges.oog20RD}}</td>

		<td align="right">{{charges.oog20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">OOG40</td>
		<td align="right">{{charges.oog40C}}</td>
		<td align="right">{{charges.oog40R}}</td>

		<td align="right">{{charges.oog40CD}}</td>
		<td align="right">{{charges.oog40RD}}</td>

		<td align="right">{{charges.oog40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">IMCO 20</td>
		<td align="right">{{charges.imco_20C}}</td>
		<td align="right">{{charges.imco_20R}}</td>

		<td align="right">{{charges.imco_20CD}}</td>
		<td align="right">{{charges.imco_20RD}}</td>

		<td align="right">{{charges.imco_20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">IMCO 40</td>
		<td align="right">{{charges.imco_40C}}</td>
		<td align="right">{{charges.imco_40R}}</td>

		<td align="right">{{charges.imco_40CD}}</td>
		<td align="right">{{charges.imco_40RD}}</td>

		<td align="right">{{charges.imco_40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">FLEXI 20</td>
		<td align="right">{{charges.flexi_20C}}</td>
		<td align="right">{{charges.flexi_20R}}</td>

		<td align="right">{{charges.flexi_20CD}}</td>
		<td align="right">{{charges.flexi_20RD}}</td>

		<td align="right">{{charges.flexi_20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">FLEXI 40</td>
		<td align="right">{{charges.flexi_40C}}</td>
		<td align="right">{{charges.flexi_40R}}</td>

		<td align="right">{{charges.flexi_40CD}}</td>
		<td align="right">{{charges.flexi_40RD}}</td>

		<td align="right">{{charges.flexi_40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">DI20</td>
		<td align="right">{{charges.di20C}}</td>
		<td align="right">{{charges.di20R}}</td>

		<td align="right">{{charges.di20CD}}</td>
		<td align="right">{{charges.di20RD}}</td>

		<td align="right">{{charges.di20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">DI40</td>
		<td align="right">{{charges.di40C}}</td>
		<td align="right">{{charges.di40R}}</td>

		<td align="right">{{charges.di40CD}}</td>
		<td align="right">{{charges.di40RD}}</td>

		<td align="right">{{charges.di40A}}</td>
       </tr>

      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total"  disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="importLift">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>		<legend class="text-center" colspan="6" >{{head}}</legend>
</tr>
		
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M20</td>
		<td align="right">{{charges.m20C}}</td>
		<td align="right">{{charges.m20R}}</td>	

		<td align="right">{{charges.m20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M40</td>
		<td align="right">{{charges.m40C}}</td>
		<td align="right">{{charges.m40R}}</td>

		<td align="right">{{charges.m40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M45</td>
		<td align="right">{{charges.m45C}}</td>
		<td align="right">{{charges.m45R}}</td>		

		<td align="right">{{charges.m45A}}</td>
       </tr>
 	

      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total"  disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="agencyMonitoringTemp">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>		<legend class="text-center" colspan="6" >{{head}}</legend>
</tr>
		
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M20</td>
		<td align="right">{{charges.m20C}}</td>
		<td align="right">{{charges.m20R}}</td>	

		<td align="right">{{charges.m20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M40</td>
		<td align="right">{{charges.m40C}}</td>
		<td align="right">{{charges.m40R}}</td>

		<td align="right">{{charges.m40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M45</td>
		<td align="right">{{charges.m45C}}</td>
		<td align="right">{{charges.m45R}}</td>		

		<td align="right">{{charges.m45A}}</td>
       </tr>
 	

      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total"  disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="ittCharges">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>		<legend class="text-center" colspan="6" >{{head}}</legend>
</tr>
		
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">20 Con</td>
		<td align="center">{{charges.d20itt}}</td>
		<td align="center">{{charges.itt20Container}}</td>	
        <td align="center">{{charges.d20totalitt}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">40 Con</td>
		<td align="center">{{charges.d40itt}}</td>
		<td align="center">{{charges.itt40Container}}</td>
        <td align="center">{{charges.d40totalitt}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">45 Con</td>
		<td align="center">{{charges.d45itt}}</td>
		<td align="center">{{charges.itt45Container}}</td>		
        <td align="center">{{charges.d45totalitt}}</td>
       </tr>
 	

      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total"  disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="lashingUnlashing">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend class="text-center"> Lashing/Unlashing Charges </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>
        <th></th>
        <th class="text-center" colspan="2">Regular</th>
</th>
		<th></th>
       </tr>		
<tr>
        <th></th>
        <th class="text-center" colspan="1">Load</th>
        <th class="text-center" colspan="1">Discharge</th>
        
		<th></th>

       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Load Moves</th>
        <th class="text-center">Discharge Moves</th>
      
		<th class="text-center">Total Moves</th>

       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">

<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">M20</td>
		<td align="center">{{charges.m20l}}</td>
		<td align="center">{{charges.m20d}}</td>	
        <td align="center">{{charges.m20l+charges.m20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">M40</td>
		<td align="center">{{charges.m40l}}</td>
		<td align="center">{{charges.m40d}}</td>
        <td align="center">{{charges.m40l+charges.m40d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">M45</td>
		<td align="center">{{charges.m45l}}</td>
		<td align="center">{{charges.m45d}}</td>
        <td align="center">{{charges.m45l+charges.m45d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">D20</td>
		<td align="center">{{charges.d20l}}</td>
		<td align="center">{{charges.d20d}}</td>
        <td align="center">{{charges.d20l+charges.d20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">D40</td>
		<td align="center">{{charges.d40l}}</td>
		<td align="center">{{charges.d40d}}</td>
        <td align="center">{{charges.d40l+charges.d40d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">D45</td>
		<td align="center">{{charges.d45l}}</td>
		<td align="center">{{charges.d45d}}</td>
        <td align="center">{{charges.d45l+charges.d45d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">R20</td>
		<td align="center">{{charges.r20l}}</td>
		<td align="center">{{charges.r20d}}</td>
        <td align="center">{{charges.r20l+charges.r20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">R40</td>
		<td align="center">{{charges.r40l}}</td>
		<td align="center">{{charges.r40d}}</td>
        <td align="center">{{charges.r40l+charges.r40d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">OOG20</td>
		<td align="center">{{charges.oog20l}}</td>
		<td align="center">{{charges.oog20d}}</td>
        <td align="center">{{charges.oog20l+charges.oog20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">OOG40</td>
		<td align="center">{{charges.oog40l}}</td>
		<td align="center">{{charges.oog40d}}</td>
        <td align="center">{{charges.oog40l+charges.oog40d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">IMCO20</td>
		<td align="center">{{charges.imco20l}}</td>
		<td align="center">{{charges.imco20d}}</td>
        <td align="center">{{charges.imco20l+charges.imco20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">IMCO40</td>
		<td align="center">{{charges.imco40l}}</td>
		<td align="center">{{charges.imco40d}}</td>
        <td align="center">{{charges.imco40l+charges.imco40d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">FLEXI20</td>
		<td align="center">{{charges.flexi20l}}</td>
		<td align="center">{{charges.flexi20d}}</td>
        <td align="center">{{charges.flexi20l+charges.flexi20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">FLEXI40</td>
		<td align="center">{{charges.flexi40l}}</td>
		<td align="center">{{charges.flexi40d}}</td>
        <td align="center">{{charges.flexi40l+charges.flexi40d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">DI20</td>
		<td align="center">{{charges.di20l}}</td>
		<td align="center">{{charges.di20d}}</td>
        <td align="center">{{charges.di20l+charges.di20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">DI40</td>
		<td align="center">{{charges.di40l}}</td>
		<td align="center">{{charges.di40d}}</td>
        <td align="center">{{charges.di40l+charges.di40d}}</td>
       </tr>

      </tbody>
     </table>   
    </div>
	
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Container Total</b></label>
		<div class="col-md-7 padding-left-0">
			
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="ctotal | number:2"  disabled>

		</div>
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Rate</b></label>
		<div class="col-md-7 padding-left-0">
			
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="rtotal | number:2"  disabled>

		</div>
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Grand Total</b></label>
		<div class="col-md-7 padding-left-0">
			
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="ctotal*rtotal | number:2"  disabled>

		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
