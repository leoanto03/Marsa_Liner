<style>
.table td {
	padding: 3px !important;
}

#loading-bar-spinner {
    pointer-events: all;
    border: none;
	width: 100%;
    height: 100%;
	cursor: wait;
    background-color: rgba(0, 0, 0, 0.6);
    left:0px !important;
    top:0% !important;
	display: flex;
	align-items: flex-start;
	justify-content: center;
	padding-top: 50px;
}

.expense-cell {
	min-width: 250px;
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
									
									<selectivity list="supplierList"
										property="disbursementAccount.supplierCode"
										ng-model="disbursementAccount.supplierCode" id="supplierCode"
										name="supplierCode" object="tempDropDownObj"
										validation="required" friendly-name="Supplier"
										form-name="disbursementAccountForm" disabled="true"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Disbursement Date
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-5 control-label" ng-if = "disbursementAccount.supplierCode != 'VGLO0006'">
									<ng-bs3-datepicker
										data-ng-model="disbursementAccount.disdisbursemnetDate"
										date-format="DD/MM/YYYY" form-name="disbursementAccountForm"
										friendly-name="Date" form-name="disbursementAccountForm"
										data-ng-change="enableTaxComponent();"
										id="disdisbursemnetDate" disabled="true" />
								</div>
								<div class="col-md-5 control-label" ng-if = "disbursementAccount.supplierCode == 'VGLO0006'">
									<ng-bs3-datepicker
										data-ng-model="disbursementAccount.disdisbursemnetDate"
										date-format="DD/MM/YYYY" form-name="disbursementAccountForm"
										friendly-name="Date" form-name="disbursementAccountForm"
										data-ng-change="enableTaxComponent();"
										id="disdisbursemnetDate"/>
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
							<!-- <div class="form-group">
								<label class="col-md-4 control-label">Vessel <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="vesselList"
										property="disbursementAccount.vesselCode"
										ng-model="disbursementAccount.vesselCode" id="vesselCode"
										name="vesselCode" object="tempDropDownObj"
										validation="required" friendly-name="Vessel"
										form-name="disbursementAccountForm"></selectivity>
									  <select ng-model="disbursementAccount.vesselCode"
                                   id="vessel_id"
                                   name="berthId"
                                   allow-single-deselect="true"
                                   chosen
                                   search_contains="true"     ng-change="getVoyage1(r)"                              
                                   ng-options="r as r.text for r in vesselList" style="width: 200px;">
                                   </select>
								</div>
							</div> -->


							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-4">
									Slot A/C <span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<!--                  <input type="text" placeholder="Search Slot A/C" ng-model="disbursementAccount.slotAccCode" name="slotAccCode"
                                                        typeahead="c  as c.vesselName for c in vesselList | filter:$viewValue | limitTo:10"  typeahead-on-select='getVoyage($item, $model, $label)'
                                                        class="form-control input-sm" required > -->
									<selectivity list="slotAccList"
										property="disbursementAccount.slotAccCode"
										ng-model="disbursementAccount.slotAccCode" id="slotAccCode"
										name="slotAccCode" validation="required"
										friendly-name="Slot A/C" form-name="disbursementAccountForm" disabled="true"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Vessel <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="vesselList"
										property="disbursementAccount.vesselCode"
										ng-model="disbursementAccount.vesselCode" id="vesselCode"
										name="vesselCode" object="tempDropDownObj"
										validation="required" friendly-name="Vessel"
										form-name="disbursementAccountForm" disabled="true"></selectivity>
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
								<label class="col-md-4 control-label">Sector <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" placeholder="sectorCode"
										ng-model="disbursementAccount.sectorCode" name="sectorCode"
										class="form-control input-sm" disabled="true">
									<!-- <selectivity list="sectorList"
										property="disbursementAccount.sectorCode"
										ng-model="disbursementAccount.sectorCode" id="sectorCode"
										name="sectorCode" object="tempDropDownObj" validation="required"
										friendly-name="sectorCode" form-name="disbursementAccountForm"></selectivity> -->
								</div>
							</div>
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
											friendly-name="Arrival Date"
											form-name="disbursementAccountForm" disabled="true"/> <span
											class="input-group-addon"> <span
											class="glyphicon glyphicon-calendar"> </span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">GRT </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="grt"
										ng-model="disbursementAccount.grt" id="grt" disabled="true">
								</div>
							</div>
							
							<div class="form-group" ng-if="isEdit=='false'">
								<label class="col-md-4 control-label">File Upload <span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<div class="input-group">


										<input type="file" class="form-control input-sm"
											validation="required" friendly-name="File Upload"
											name="excelfile" ng-model="excelfile"
											form-name="disbursementAccountForm"
											onchange="angular.element(this).scope().uploadFile(this)" />
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File">
												Add File
												<!-- <i class="fa fa-plus"></i> -->
											</button>
										</span>
									</div>

									<div class=""
										ng-repeat="(tIndex, filelist) in disbursementAccount.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{disbursementAccount.disbursemnetCode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
										<div ng-if="filelist.disbursementid!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>

										<div ng-if="filelist.disbursementid==''">
											{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>

										</div>

									</div>
								</div>
							</div>


							<div class="form-group" ng-if="isEdit=='true'">
								<label class="col-md-4 control-label">File Upload <span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<div class="input-group">


										<input type="file" class="form-control input-sm"
											friendly-name="File Upload" name="excelfile"
											ng-model="excelfile" form-name="disbursementAccountForm"
											onchange="angular.element(this).scope().uploadFile(this)" />
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File">
												Add File
												<!-- <i class="fa fa-plus"></i> -->
											</button>
										</span>
									</div>

									<div class=""
										ng-repeat="(tIndex, filelist) in disbursementAccount.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{disbursementAccount.disbursemnetCode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
										<div ng-if="filelist.disbursementid!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>

										<div ng-if="filelist.disbursementid==''">
											{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>

										</div>

									</div>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Company <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="companyList"
										ng-model="disbursementAccount.companyCode"
										property="disbursementAccount.companyCode" id="companyCode"
										name="companyCode" validation="required"
										friendly-name="Company" form-name="disbursementAccountForm" disabled="true"></selectivity>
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
								<label class="col-md-4 control-label">Last Submitted MSA
								</label>
								<div class="col-md-3" style="margin-top: 7px;">
									{{disbursementAccount.monthOfYear}}</div>

							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Month/Year <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-3">
									<selectivity list="monthList"
										property="disbursementAccount.month"
										ng-model="disbursementAccount.month" id="month" name="month"
										validation="required" friendly-name="Month"
										form-name="disbursementAccountForm" disabled="true"></selectivity>
								</div>
								<div class="col-md-2">
									<selectivity list="yearList"
										property="disbursementAccount.year"
										ng-model="disbursementAccount.year" id="year" name="year"
										validation="required" friendly-name="year"
										form-name="disbursementAccountForm" disabled="true"></selectivity>
								</div>
								<!-- <i class="fa fa-info-circle  text" data-ng-click="mda(disbursementAccount.supplierCode)"></i> -->
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label">Voyage <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<!-- <input type="text" placeholder="Search Voyage" ng-model="disbursementAccount.voyageNo" name="voyageNo" 
                                          typeahead="c  as c.voyageNo for c in voyageList | filter:$viewValue | limitTo:10"  typeahead-on-select='getPort($item, $model, $label)'
                                          class="form-control input-sm" required >   -->
									<selectivity list="voyageList"
										property="disbursementAccount.voyageNo"
										ng-model="disbursementAccount.voyageNo" id="voyageNo"
										name="voyageNo" validation="required" friendly-name="Voyage"
										form-name="disbursementAccountForm" disabled="true"></selectivity>
								</div>
								<div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" >
		                             <i class="fa fa-refresh text-primary" style="color:red"
									style="cursor: pointer;"  ng-click="refreshPortCost()"
									data-toggle="tooltip" data-original-title="Port Cost Refresh" tooltip></i>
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
									<selectivity list="portList" 
										property="disbursementAccount.portCode"
										ng-model="disbursementAccount.portCode" id="portCode"
										name="portCode" object="tempDropDownObj" validation="required"
										friendly-name="Port" form-name="disbursementAccountForm" disabled="true"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Exchange Rate <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm text-right"
										name="exchangeRate"
										ng-change="changedExrate(disbursementAccount.exchangeRate)"
										ng-model="disbursementAccount.exchangeRate"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
										validation="required" friendly-name="Exchange Rate"
										form-name="disbursementAccountForm" id="exchangeRate"
										ng-keyup="exchageratehdr(disbursementAccount.exchangeRate)"
										ng-blur="exchageratehdrVal(disbursementAccount.exchangeRate)">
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
											ng-model="disbursementAccount.sailedDate"
											placeholder="dd/mm/yyyy" id="sailedDate"
											value="{{disbursementAccount.sailedDate}}" /> <span
											class="input-group-addon"> <span
											class="glyphicon glyphicon-calendar" disabled="true"> </span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">NRT </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="nrt"
										ng-model="disbursementAccount.nrt" id="nrt" disabled="true">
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
								<!-- <th class="width_5 text-center">Action</th> -->
							</tr>
						</thead>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.containerList"
							ng-if='disbursementAccount.containerList.length>2'>
							<tr>
								<td>
									<div class="row">
										<div class="col-xs-12">
										
				<!-- <a id="daloading" href="filePath/DA Loading Details.xlsx" data-ng-click="exportContainer(row.buttonOperation)" download="DA Loading Details.xlsx"> -->
		             <span tooltip="{{row.buttonOperation}}" class="tool-tip-span font-blue" data-ng-click="exportContainer(row.buttonOperation)" >{{row.buttonOperation}}</span>
		        <!--  </a> -->
		         
		         
		         <div class="test1"></div>
		         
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
								
								<!-- <td ng-if="trIndex>'1'" align='center'>
									<div class="row" >
										<div class="col-xs-12" >
											<i class="fa fa-download" 
									data-ng-click="exportContainer()"></i>
										</div>
									</div>
								</td> -->
							</tr>
						</tbody>
					</table>
				</div>
				<div class="table-responsive clear">
					<table class="table table-striped b-t b-light expense-table">
						<thead>



							<!-- 							<tr ng-if="disbursementAccount.companyCode!='C0001'"> -->

							<!-- 								<th colspan=7></th> -->

							<!-- 								<th colspan=2 class="text-center">As Per System</th> -->

							<!-- 							</tr> -->



							<tr>

								<th colspan=5></th>
								<th colspan=2 class="text-center">Actual</th>
								<th colspan=2 class="text-center">As Per System</th>
								<th colspan=3></th>

							</tr>

							<tr>
								<th colspan=1 class="width_1"><label
									class="i-checks m-b-none"> <input type="checkbox"
										name="post[]" ng-model="selectall"
										ng-click="selectAll(selectall)"> <i></i>
								</label></th>
								
								<!-- <th colspan=1 class="width_13 text-center">Expense Type<span
									style="color: red;">*</span></label></th> -->
								<th colspan=1 class="width_13 text-center">Expense<span
									style="color: red;">*</span></label></th>
							
								<th colspan=1 class="width_10 text-center">Invoice No.</th>
								<th colspan=1 class="width_10 text-center"
									ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'">Vendor</th>
								
								<th colspan=1 class=" width_5 text-center">Currency</label></th>
								<th colspan=1 class=" width_6 text-center">Rate<span
									style="color: red;">*</span></label></th>






								<th colspan=1 class="width_8 text-center">TC Amt<span
									style="color: red;">*</span></th>
								<th colspan=1 class="width_8 text-center">BC Amt<span
									style="color: red;">*</span></th>



								<th colspan=1 class="width_8 text-center">TC Amt<span
									style="color: red;">*</span></label></th>
								<th colspan=1 class="width_8 text-center">BC Amt<span
									style="color: red;">*</span></label></th>
									<th colspan=1 class="width_1 text-center"><span
									></span></label></th>
									<!-- ADDED BY SUGAND -->
								<th colspan=1 class="width_8" ng-if='disbursementAccount.postpone'><label
									class="i-checks m-b-none"> <input type="checkbox" 
										name="post[]" ng-model="selectallpostponed"
										ng-click="selectAllpostponed(selectallpostponed)"> <i></i>
								</label> Postpone</th>
								<!-- END -->
								
								<th colspan=1 class="width_8 text-center">Remarks<span
									></span></label></th>
								<th colspan=1 class="width_3 text-center">DA Code<span
									"></span></label></th>
								<th colspan=1 class="width_3 text-center" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'">Auto Entry<span style="color: red;">*</span></label></th>
								<!-- {{companyCurrency}} -->
								<!--  <th  colspan=1 class="width_1"></th> -->
							</tr>
						</thead>
						<th style="background-color:lightblue;text-align: center;" colspan="14">AGENCY CHARGES</th>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables"
							ng-controller="tableCtrl" style="expense-body">
							<tr ng-if=" row.expenseType =='EC005'">

								<td class=""><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.select"
										ng-disabled="row.rowDisabled" ng-click="selectone(row,trIndex)" 
										ng-keyup="totalAmtCalc(row,trIndex)">
										<i></i> </label></td>
										
										



								<!-- <td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select"
										ng-disabled="row.status=='A'"><i></i></label></td> -->
								<!--   <td><label class="m-b-none" ng-model="row.siNo">{{row.siNo}}</label></td> -->
								<!-- <td>
          <selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
         </td> -->
								<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqId{{trIndex}}" name="dtlSeqId{{trIndex}}"
												data-ng-model="row.dtlSeqId" ng-disabled="row.status=='A'" />
										</div>
									</div>
								</td>



								<!-- <td><selectivity list="expenseTypeList"
										property="row.expenseType" id="expenseType{{trIndex}}"
										object="tempDropDownObj"
										disabled="row.isDisabled || row.status=='A'">
									ng-model="row.expenseType" name ="expenseType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense Type)'}}" form-name = "disbursementAccountForm"></selectivity></td> -->
								<td class="expense-cell"><selectivity list="expenseList" property="row.expense"
										ng-if="isExpSel" id="expense{{trIndex}}"
										object="tempDropDownObj"
										disabled="row.isDisabled || row.status=='A'">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity> <input
									type="text" class="form-control input-sm" ng-if="isExpText"
									id="refId{{trIndex}}" name="refId{{trIndex}}"
									data-ng-model="row.expense" disabled /></td>




								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="invoiceNo{{trIndex}}"
												name="invoiceNo{{trIndex}}" data-ng-model="row.invoiceNo"
												ng-disabled="(row.status=='A') || row.rowDisabled" />
										</div>
									</div>
								</td>
								
								<td ng-if="row.expenseType =='EC001' && (disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004')"><selectivity list="vendorList"
										property="row.vendorCode" 
										id="vendorCode{{trIndex}}"
										>
									ng-model="row.vendorCode" name ="vendorCode{{trIndex}}"
									friendly-name="{{ 'Row' + $index +
									'vendor Code)'}}" form-name = "disbursementAccountForm"></selectivity></td>


								<td ng-if="row.expenseType !='EC001' && (disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004')">
								
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="vendorCode{{trIndex}}"
												name="vendorCode{{trIndex}}" data-ng-model="row.vendorCode"
												disabled />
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
												friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}"
												ng-disabled="(row.status=='A') || row.rowDisabled">
										</div>
									</div>
								</td>




								<td ng-if="row.expenseType!='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmount{{trIndex}}" ng-model="row.actualtcAmount"
												name="tcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationTCTableAgency(row.actualtcAmount,trIndex,row)"
												ng-blur="actualamountCalculationTCTableCondAgency(row.actualtcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}"
												>
												
										</div>
									</div>
								</td>

								<td ng-if="row.expenseType=='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmount{{trIndex}}" ng-model="row.actualtcAmount"
												name="tcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationTCTable(row.actualtcAmount,trIndex,row)"
												ng-blur="actualamountCalculationTCTableCond(row.actualtcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}"
												ng-disabled="row.rowDisabled">
										</div>
									</div>
								</td>

								<td ng-if="row.expenseType!='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmount{{trIndex}}" ng-model="row.actualbcAmount"
												name="actualbcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationBCTableAgency(row.actualbcAmount,trIndex,row)"
												ng-blur="actualamountCalculationBCTableCondAgency(row.actualbcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}"
												>
										</div>
									</div>
								</td>



								<td ng-if="row.expenseType=='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmount{{trIndex}}" ng-model="row.actualbcAmount"
												name="actualbcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationBCTable(row.actualbcAmount,trIndex,row)"
												ng-blur="actualamountCalculationBCTableCond(row.actualbcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}"
												ng-disabled="row.rowDisabled">
										</div>
									</div>
								</td>



								<td>
								
								   <div class="row" ng-if = "!isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmount{{trIndex}}" ng-model="row.tcAmount | number:2"
												name="tcAmount{{trIndex}}"
												ng-disabled="row.isDisabled || row.status=='A'"
												ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" readOnly>
										</div>
									</div>
								
									<div class="row" ng-if = "isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmount{{trIndex}}" ng-model="formattedTcAmount | number:2"
												name="tcAmount{{trIndex}}"
												ng-disabled="row.isDisabled || row.status=='A'"
												ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" 
												placeholder="-" readOnly>
										</div>
									</div>
								</td>
								<td>
									<div class="row" ng-if = "!isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="bcAmount{{trIndex}}" ng-model="row.bcAmount | number:2"
												name="bcAmount{{trIndex}}"
												ng-disabled="row.isDisabled || row.status=='A'"
												ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" readOnly>
										</div>
										
									</div>
									
									<div class="row" ng-if = "isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="bcAmount{{trIndex}}" ng-model="formattedBcAmount | number:2"
												name="bcAmount{{trIndex}}"
												ng-disabled="row.isDisabled || row.status=='A'"
												ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" 
												placeholder="-" readOnly>
										</div>
										
									</div>
									
								</td>
								
								<td>
								
								<div ng-if = "!isAgent1">
								<div
											class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
									ng-if="row.expense=='ED038'"		>
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="chargesInfo(row)"
												data-toggle="tooltip" data-original-title="Info" tooltip></i>
										</div>
								</div>		
									
								<div ng-if = "isAgent1">
									<div
											class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
									ng-if="row.expense=='ED038'"		>
											<!-- <i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="chargesInfo(row)"
												data-toggle="tooltip" data-original-title="Info" tooltip></i> -->
										</div>	
								</div>			
										
									<div
											class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
									ng-if="row.expenseType=='EC001' && row.tcAmount > 0"		>
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="exportPortTariff()"
												data-toggle="tooltip" data-original-title="Port Tariff Details" tooltip></i>
												 <a id="tbPortExcelExport" style="display: none" href={{disbursementAccount.filePath}} download={{disbursementAccount.fileName}}></a>
 											<!-- <a id="tbPortExcelExport" style="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a> -->
										</div>
								</td>
								
								
								<td class="" ng-if='disbursementAccount.postpone'><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.postponed" 
										ng-click="selectpostponed(row.postponed,trIndex)" 
										>
										<i></i> </label></td>


								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="remarks{{trIndex}}"
												name="remarks{{trIndex}}" data-ng-model="row.remarks" ng-disabled="row.rowDisabled"/>
										</div>
									</div>
								</td>


									
								
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-center" style="width: 70px;"
												id="daCode{{trIndex}}" ng-model="row.daCode"
												form-name="disbursementAccountForm"
												name="daCode{{trIndex}}"
												ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(daCode)'}}"
												ng-disabled="true">
										</div>
									</div>
								</td>
								
								<!-- <td class="" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'"><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.autoEntry">
										<i></i> </label></td> -->
										
							<td class="" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'">
							<selectivity list="autoEntryList" 
										property="row.autoEntry"
										ng-model="row.autoEntry" 
										
										friendly-name="Port" form-name="disbursementAccountForm"></selectivity>
							</td>
							
							
							</tr>
<!-- 																			ng-click="exportPortTariff(row)"
 -->							
							<!-- && row.expenseType!='EC005'	ng-show="disbursementAccount.indiaPort &&  (disbursementAccount.portCode.indexOf('INTUT')>0 || disbursementAccount.portCode.indexOf('INKRI')>0 || disbursementAccount.portCode.indexOf('ADANI')>0 || disbursementAccount.portCode.indexOf('IMICT')>0 || disbursementAccount.portCode.indexOf('INPAV')>0 || disbursementAccount.portCode.indexOf('INHZA')>0)"
							 disbursementAccount.indiaPort -->
							<tr
								ng-show="disbursementAccount.indiaPort && (disbursementAccount.portCode.indexOf('INCOK')>0  || disbursementAccount.portCode.indexOf('INTUT')>0 || disbursementAccount.portCode.indexOf('INKRI')>0 || disbursementAccount.portCode.indexOf('ADANI')>0 || disbursementAccount.portCode.indexOf('INPAV')>0 || disbursementAccount.portCode.indexOf('INHZA')>0)  && row.expenseType=='EC005'">
<td></td>
								<!-- <td ng-if="row.expenseType!='EC005'"><label
									class="i-checks m-b-none"></label> <label class="i-checks">
										<input type="checkbox" class="checkbox style-0"
										checked="checked" ng-false-value="'N'" ng-true-value="'Y'"
										name="chkIndTax" id="chkIndTax" ng-model="row.chkIndTax"
										ng-click="chkIndTax(row)"> <i></i>
								</label></td> -->

								<td colspan="1" ng-if="!isGST && row.expenseType!='EC005'">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">Ser.Tax-14% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												id="serviceTax{{trIndex}}" ng-model="row.serviceTax"
												name="serviceTax" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Service Tax)'}}" />
										</div>
									</div>
								</td>


								<td colspan="2" ng-if="!isGST && row.expenseType!='EC005'">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Swachh.Tax -0.5
											% </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="swachhBharatTax{{trIndex}}"
												ng-model="row.swachhBharatTax"
												name="swachhBharatTax{{trIndex}}" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="!isGST && row.expenseType!='EC005'">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> Krishi.Tax-0.5%
										</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												id="krishiKalyanTax{{trIndex}}"
												ng-model="row.krishiKalyanTax"
												name="krishiKalyanTax{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								<td ng-if="isGST && row.expenseType!='EC005'">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Tax</label>
										<div class="col-md-3">
											<!-- <label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterState" ng-model="row.isInterState"
												ng-click="chkIndTax(row)" ng-disabled="row.status=='A'">
												<i></i></label> -->
										</div>
									</div>
								</td>
								
								
								<!-- <td colspan="2"
									ng-if="isGST && row.isInterState && row.expenseType!='EC005'">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST" name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<!-- <td colspan="2"
									ng-if="isGST && row.isInterState && row.expenseType!='EC005'"></td> -->
								<!-- <td colspan="2"
									ng-if="isGST && !row.isInterState && row.expenseType!='EC005'">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td> -->
								<td colspan="2"
									ng-if="isGST && !row.isInterState && row.expenseType!='EC005'">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
								<td></td>
								
								<!-- <td ng-if="row.expenseType!='EC005'"></td> -->
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTax"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTax"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td ng-if="row.expenseType!='EC005'">
								  <div ng-if = "!isAgent1">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>
								</div>
									
									<div ng-if = "isAgent1">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="formattedtcTaxAsp"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm" placeholder="-">
									</div>
                                   </div>
								</td>
								<td ng-if="row.expenseType!='EC005'">
								<div ng-if = "!isAgent1">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>
								</div>	
									<div ng-if = "isAgent1">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="formattedbcTaxAsp"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm" placeholder="-">
									</div>
                                  </div>
								</td>
							</tr>

							<tr
								ng-show="(disbursementAccount.indiaPort && (disbursementAccount.portCode.indexOf('INCOK')<0  && disbursementAccount.portCode.indexOf('INTUT')<0 && disbursementAccount.portCode.indexOf('INKRI')<0 && disbursementAccount.portCode.indexOf('ADANI')<0  && disbursementAccount.portCode.indexOf('INPAV')<0 && disbursementAccount.portCode.indexOf('INHZA')<0 )   && row.expenseType=='EC005') 
								">
<td></td>
								<!-- <td><label class="i-checks m-b-none"></label> <label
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
												id="serviceTax{{trIndex}}" ng-model="row.serviceTax"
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
												ng-model="row.swachhBharatTax"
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
												ng-model="row.krishiKalyanTax"
												name="krishiKalyanTax{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								<td ng-if="isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Tax</label>
										<div class="col-md-3">
											<!-- <label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterState" ng-model="row.isInterState"
												ng-click="chkIndTax(row)" ng-disabled="row.status=='A'">
												<i></i></label> -->
										</div>
									</div>
								</td>
								
								<!-- <td colspan="2" ng-if="isGST && row.isInterState">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST" name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<!-- <td colspan="2" ng-if="isGST && row.isInterState"></td> -->
								<!-- <td colspan="2" >
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td> -->
								<td colspan="2" ng-if="isGST && !row.isInterState"></td>
								<td></td>
								<!-- <td colspan="2" >
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" />
										</div>
									</div>
								</td> -->
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTax"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTax"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								
								<td>
								   <div ng-if = "!isAgent1">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>
								</div>	
								
								<div ng-if = "isAgent1">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="formattedtcTaxAsp"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm" placeholder="-">
									</div>
								</div>

								</td>
								<td>
								<div ng-if = "!isAgent1">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>
								</div>
									<div ng-if = "isAgent1">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="formattedbcTaxAsp"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm" placeholder="-">
									</div>
									</div>

								</td>
							</tr>

						</tbody>
						
						<tbody>
						
						<!-- AGENCY TOTAL -->
						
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
		
		
									<div class="row" ng-if = "!isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencytcWOTAsp | number:2" readonly
									name="TC Sub Total" placeholder="0.0">
												
										</div>
									</div>
									
									<div class="row" ng-if = "isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="formattedTotalAmount" readonly
									name="TC Sub Total" placeholder="-">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row" ng-if = "!isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencybcWOTAsp | number:2" readonly
									name="BC Sub Total" placeholder="0.0">
												
										</div>
									</div>
									
									<div class="row" ng-if = "isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="formattedTotalAmount" readonly
									name="BC Sub Total" placeholder="-">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
						
						<!-- GST -->
						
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
											<label class="col-md-13 control-label" >GST Total</label>
											<!-- <label ng-if="disbursementAccount.uaeport" class="col-md-13 control-label" >VAT Total</label> -->	
										</div>
									</div>
								</td>
								
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencytcTax" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencybcTax" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row" ng-if = "!isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencytcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
									
									<div class="row" ng-if = "isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="formattedTotalAmount" readonly
									name="TC Total" placeholder="-">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row" ng-if = "!isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencybcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
									
									<div class="row" ng-if = "isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="formattedTotalAmount" readonly
									name="TC Total" placeholder="-">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
							
							<!--  -->
							
							
							
							
							
							<!--  TOTAL -->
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
											<label class="col-md-13 control-label" style="width: 130px;" >Agency Total with GST </label>
											<!-- <label ng-if="disbursementAccount.uaeport" class="col-md-13 control-label" style="width: 130px;" >Agency Total with VAT </label> -->	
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
		
		
									<div class="row" ng-if = "!isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalAgencyTCAmount | number:2" readonly
									name="TC Sub Total" placeholder="0.0">
												
										</div>
									</div>
									
									<div class="row" ng-if = "isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="formattedTotalAmount" readonly
									name="TC Sub Total" placeholder="-">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row" ng-if = "!isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalAgencyBCAmount | number:2" readonly
									name="BC Sub Total" placeholder="0.0">
												
										</div>
									</div>
									
									<div class="row" ng-if = "isAgent1">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="formattedTotalAmount" readonly
									name="BC Sub Total" placeholder="-">
												
										</div>
									</div>
								</td>
						

								
							
							</tr>
							</tbody>
						
						
						<!-- PORT EXPENSES BY SUGAND-->
						<th style="background-color:lightblue;text-align: center;" colspan="14">MARINE CHARGES</th>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables"
							ng-controller="tableCtrl">
							<tr ng-if=" (row.chargeExpType =='PORT EXPENSES' || row.chargeExpType == null || row.chargeExpType =='' || row.chargeExpType ==undefined) && row.expenseType =='EC001'">

								<td class=""><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.select"
										ng-disabled="row.rowDisabled" ng-click="selectone(row,trIndex)" 
										ng-keyup="totalAmtCalc(row,trIndex)">
										<i></i> </label></td>
										
										



								<!-- <td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select"
										ng-disabled="row.status=='A'"><i></i></label></td> -->
								<!--   <td><label class="m-b-none" ng-model="row.siNo">{{row.siNo}}</label></td> -->
								<!-- <td>
          <selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
         </td> -->
								<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqId{{trIndex}}" name="dtlSeqId{{trIndex}}"
												data-ng-model="row.dtlSeqId" ng-disabled="row.status=='A'" />
										</div>
									</div>
								</td>



								<!-- <td><selectivity list="expenseTypeList"
										property="row.expenseType" id="expenseType{{trIndex}}"
										object="tempDropDownObj"
										disabled="row.isDisabled || row.status=='A'">
									ng-model="row.expenseType" name ="expenseType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense Type)'}}" form-name = "disbursementAccountForm"></selectivity></td> -->
								<td class="expense-cell"><selectivity list="expenseList" property="row.expense"
										ng-if="isExpSel" id="expense{{trIndex}}"
										object="tempDropDownObj"
										disabled="row.isDisabled || row.status=='A'">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity> <input
									type="text" class="form-control input-sm" ng-if="isExpText"
									id="refId{{trIndex}}" name="refId{{trIndex}}"
									data-ng-model="row.expense" disabled /></td>




								
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="invoiceNo{{trIndex}}"
												name="invoiceNo{{trIndex}}" data-ng-model="row.invoiceNo"
												ng-disabled="(row.status=='A') || row.rowDisabled" />
										</div>
									</div>
								</td>
								
								<td ng-if="row.expenseType =='EC001' && (disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004')"><selectivity list="vendorList"
										property="row.vendorCode" 
										id="vendorCode{{trIndex}}"
										>
									ng-model="row.vendorCode" name ="vendorCode{{trIndex}}"
									friendly-name="{{ 'Row' + $index +
									'vendor Code)'}}" form-name = "disbursementAccountForm"></selectivity></td>


								<td ng-if="row.expenseType !='EC001' && (disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004')">
								
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="vendorCode{{trIndex}}"
												name="vendorCode{{trIndex}}" data-ng-model="row.vendorCode"
												disabled />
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
												friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}"
												ng-disabled="(row.status=='A') || row.rowDisabled">
										</div>
									</div>
								</td>




								<td ng-if="row.expenseType!='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmount{{trIndex}}" ng-model="row.actualtcAmount"
												name="tcAmount{{trIndex}}" disabled
												ng-keyup="actualamountCalculationTCTable(row.actualtcAmount,trIndex,row)"
												ng-blur="actualamountCalculationTCTableCond(row.actualtcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}"
												>
												
										</div>
									</div>
								</td>

								<td ng-if="row.expenseType=='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmount{{trIndex}}" ng-model="row.actualtcAmount"
												name="tcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationTCTable(row.actualtcAmount,trIndex,row)"
												ng-blur="actualamountCalculationTCTableCond(row.actualtcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}"
												ng-disabled="row.rowDisabled">
										</div>
									</div>
								</td>

								<td ng-if="row.expenseType!='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmount{{trIndex}}" ng-model="row.actualbcAmount"
												name="actualbcAmount{{trIndex}}" disabled
												ng-keyup="actualamountCalculationBCTable(row.actualbcAmount,trIndex,row)"
												ng-blur="actualamountCalculationBCTableCond(row.actualbcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}"
												>
										</div>
									</div>
								</td>



								<td ng-if="row.expenseType=='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmount{{trIndex}}" ng-model="row.actualbcAmount"
												name="actualbcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationBCTable(row.actualbcAmount,trIndex,row)"
												ng-blur="actualamountCalculationBCTableCond(row.actualbcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}"
												ng-disabled="row.rowDisabled">
										</div>
									</div>
								</td>







								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmount{{trIndex}}" ng-model="row.tcAmount | number:2"
												name="tcAmount{{trIndex}}"
												ng-disabled="row.isDisabled || row.status=='A'"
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
												name="bcAmount{{trIndex}}"
												ng-disabled="row.isDisabled || row.status=='A'"
												ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" readOnly>
										</div>
										
									</div>
								</td>
								
								<td><div
											class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
									ng-if="row.expense=='ED038'"		>
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="chargesInfo(row)"
												data-toggle="tooltip" data-original-title="Info" tooltip></i>
										</div>
										
										
									<div
											class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
									ng-if="row.expenseType=='EC001' && row.tcAmount > 0"		>
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="exportPortTariff()"
												data-toggle="tooltip" data-original-title="Port Tariff Details" tooltip></i>
												 <a id="tbPortExcelExport" style="display: none" href={{disbursementAccount.filePath}} download={{disbursementAccount.fileName}}></a>
 											<!-- <a id="tbPortExcelExport" style="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a> -->
										</div>
								</td>
								
								<td class="" ng-if='disbursementAccount.postpone'><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.postponed" 
										ng-click="selectpostponed(row.postponed,trIndex)" 
										>
										<i></i> </label></td>


								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="remarks{{trIndex}}"
												name="remarks{{trIndex}}" data-ng-model="row.remarks" ng-disabled="row.rowDisabled"/>
										</div>
									</div>
								</td>


									
								
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-center" style="width: 70px;"
												id="daCode{{trIndex}}" ng-model="row.daCode"
												form-name="disbursementAccountForm"
												name="daCode{{trIndex}}"
												ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(daCode)'}}"
												ng-disabled="true">
										</div>
									</div>
								</td>
								
								<!-- <td class="" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'"><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.autoEntry">
										<i></i> </label></td> -->
										
							<td class="" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'">
							<selectivity list="autoEntryList" 
										property="row.autoEntry"
										ng-model="row.autoEntry" 
										
										friendly-name="Port" form-name="disbursementAccountForm"></selectivity>
							</td>
							
							
							</tr>
<!-- 																			ng-click="exportPortTariff(row)"
 -->							
							<!-- && row.expenseType!='EC005'	ng-show="disbursementAccount.indiaPort &&  (disbursementAccount.portCode.indexOf('INTUT')>0 || disbursementAccount.portCode.indexOf('INKRI')>0 || disbursementAccount.portCode.indexOf('ADANI')>0 || disbursementAccount.portCode.indexOf('IMICT')>0 || disbursementAccount.portCode.indexOf('INPAV')>0 || disbursementAccount.portCode.indexOf('INHZA')>0)"
							 disbursementAccount.indiaPort -->
							<tr
								ng-show="((row.chargeExpType =='PORT EXPENSES' || row.chargeExpType == null || row.chargeExpType =='' || row.chargeExpType ==undefined) && row.expenseType =='EC001' && row.serviceTaxFlag && disbursementAccount.indiaPort && (disbursementAccount.portCode.indexOf('INCOK')>0  || disbursementAccount.portCode.indexOf('INTUT')>0 || disbursementAccount.portCode.indexOf('INKRI')>0 || disbursementAccount.portCode.indexOf('ADANI')>0 || disbursementAccount.portCode.indexOf('INPAV')>0 || disbursementAccount.portCode.indexOf('INHZA')>0) ) ">
<td></td>
								<!-- <td ng-if="row.expenseType!='EC005'"><label
									class="i-checks m-b-none"></label> <label class="i-checks">
										<input type="checkbox" class="checkbox style-0"
										checked="checked" ng-false-value="'N'" ng-true-value="'Y'"
										name="chkIndTax" id="chkIndTax" ng-model="row.chkIndTax"
										ng-click="chkIndTax(row)"> <i></i>
								</label></td> -->

								<td colspan="1" ng-if="!isGST && row.expenseType!='EC005'">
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


								<td colspan="2" ng-if="!isGST && row.expenseType!='EC005'">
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
								<td colspan="2" ng-if="!isGST && row.expenseType!='EC005'">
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
								<td ng-if="isGST && row.expenseType!='EC005'">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Tax</label>
										<div class="col-md-3">
											<!-- <label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterState" ng-model="row.isInterState"
												ng-click="chkIndTax(row)" ng-disabled="row.status=='A'">
												<i></i></label> -->
										</div>
									</div>
								</td>
								
								
								<!-- <td colspan="2"
									ng-if="isGST && row.isInterState && row.expenseType!='EC005'">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST" name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<!-- <td colspan="2"
									ng-if="isGST && row.isInterState && row.expenseType!='EC005'"></td> -->
								<!-- <td colspan="2"
									ng-if="isGST && !row.isInterState && row.expenseType!='EC005'">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td> -->
								<td colspan="2"
									ng-if="isGST && !row.isInterState && row.expenseType!='EC005'">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
								<td></td>
								
								<!-- <td ng-if="row.expenseType!='EC005'"></td> -->
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTax | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTax | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
							</tr>

							<tr
								ng-show="(row.serviceTaxFlag && disbursementAccount.indiaPort && (disbursementAccount.portCode.indexOf('INCOK')<0  && disbursementAccount.portCode.indexOf('INTUT')<0 && disbursementAccount.portCode.indexOf('INKRI')<0 && disbursementAccount.portCode.indexOf('ADANI')<0  && disbursementAccount.portCode.indexOf('INPAV')<0 && disbursementAccount.portCode.indexOf('INHZA')<0 )   &&  (row.chargeExpType =='PORT EXPENSES' || row.chargeExpType == null || row.chargeExpType =='' || row.chargeExpType ==undefined) && row.expenseType =='EC001') 
								|| (disbursementAccount.uaeport && row.serviceTaxFlag  &&  (row.chargeExpType =='PORT EXPENSES' || row.chargeExpType == null || row.chargeExpType =='' || row.chargeExpType ==undefined) && row.expenseType =='EC001')">
<td></td>
								<!-- <td><label class="i-checks m-b-none"></label> <label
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
										<label class="col-md-9 control-label">Tax</label>
										<div class="col-md-3">
											<!-- <label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterState" ng-model="row.isInterState"
												ng-click="chkIndTax(row)" ng-disabled="row.status=='A'">
												<i></i></label> -->
										</div>
									</div>
								</td>
								
								<!-- <td colspan="2" ng-if="isGST && row.isInterState">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST" name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<!-- <td colspan="2" ng-if="isGST && row.isInterState"></td> -->
								<!-- <td colspan="2" >
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td> -->
								<td colspan="2" ng-if="isGST && !row.isInterState"></td>
								<td></td>
								<!-- <td colspan="2" >
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" />
										</div>
									</div>
								</td> -->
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
											<label  class="col-md-13 control-label" >GST Total</label>
											<!-- <label ng-if="disbursementAccount.uaeport" class="col-md-13 control-label" >VAT Total</label> -->	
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
										<div class="col-xs-17">
											<label class="col-md-13 control-label" >Port Total with GST </label>
											<!-- <label ng-if="disbursementAccount.uaeport" class="col-md-13 control-label" >Port Total with VAT </label> -->	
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
						
						<!-- TERMINAL/CONTAINER CHARGES BY SUGAND -->
						<th style="background-color:lightblue;text-align: center;" colspan="14">TERMINAL/CONTAINER</th>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables"
							ng-controller="tableCtrl">
							<tr ng-if=" row.chargeExpType =='TERMINAL/CONTAINER' && row.expenseType =='EC001'">

								<td class=""><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.select"
										ng-disabled="row.rowDisabled" ng-click="selectone(row,trIndex)" 
										ng-keyup="totalAmtCalc(row,trIndex)">
										<i></i> </label></td>
										
										



								
								<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqId{{trIndex}}" name="dtlSeqId{{trIndex}}"
												data-ng-model="row.dtlSeqId" ng-disabled="row.status=='A'" />
										</div>
									</div>
								</td>



								
								<td class="expense-cell"><selectivity list="expenseList" property="row.expense"
										ng-if="isExpSel" id="expense{{trIndex}}"
										object="tempDropDownObj"
										disabled="row.isDisabled || row.status=='A'">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity> <input
									type="text" class="form-control input-sm" ng-if="isExpText"
									id="refId{{trIndex}}" name="refId{{trIndex}}"
									data-ng-model="row.expense" disabled /></td>




							
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="invoiceNo{{trIndex}}"
												name="invoiceNo{{trIndex}}" data-ng-model="row.invoiceNo"
												ng-disabled="(row.status=='A') || row.rowDisabled" />
										</div>
									</div>
								</td>
								
								<td ng-if="row.expenseType =='EC001' && (disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004')"><selectivity list="vendorList"
										property="row.vendorCode" 
										id="vendorCode{{trIndex}}"
										>
									ng-model="row.vendorCode" name ="vendorCode{{trIndex}}"
									friendly-name="{{ 'Row' + $index +
									'vendor Code)'}}" form-name = "disbursementAccountForm"></selectivity></td>


								<td ng-if="row.expenseType !='EC001' && (disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004')">
								
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="vendorCode{{trIndex}}"
												name="vendorCode{{trIndex}}" data-ng-model="row.vendorCode"
												disabled />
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
												friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}"
												ng-disabled="(row.status=='A') || row.rowDisabled">
										</div>
									</div>
								</td>




								<td ng-if="row.expenseType!='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmount{{trIndex}}" ng-model="row.actualtcAmount"
												name="tcAmount{{trIndex}}" disabled
												ng-keyup="actualamountCalculationTCTable(row.actualtcAmount,trIndex,row)"
												ng-blur="actualamountCalculationTCTableCond(row.actualtcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}"
												>
												
										</div>
									</div>
								</td>

								<td ng-if="row.expenseType=='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmount{{trIndex}}" ng-model="row.actualtcAmount"
												name="tcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationTCTable(row.actualtcAmount,trIndex,row)"
												ng-blur="actualamountCalculationTCTableCond(row.actualtcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}"
												ng-disabled="row.rowDisabled">
										</div>
									</div>
								</td>

								<td ng-if="row.expenseType!='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmount{{trIndex}}" ng-model="row.actualbcAmount"
												name="actualbcAmount{{trIndex}}" disabled
												ng-keyup="actualamountCalculationBCTable(row.actualbcAmount,trIndex,row)"
												ng-blur="actualamountCalculationBCTableCond(row.actualbcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}"
												>
										</div>
									</div>
								</td>



								<td ng-if="row.expenseType=='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmount{{trIndex}}" ng-model="row.actualbcAmount"
												name="actualbcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationBCTable(row.actualbcAmount,trIndex,row)"
												ng-blur="actualamountCalculationBCTableCond(row.actualbcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}"
												ng-disabled="row.rowDisabled">
										</div>
									</div>
								</td>







								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmount{{trIndex}}" ng-model="row.tcAmount | number:2"
												name="tcAmount{{trIndex}}"
												ng-disabled="row.isDisabled || row.status=='A'"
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
												name="bcAmount{{trIndex}}"
												ng-disabled="row.isDisabled || row.status=='A'"
												ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" readOnly>
										</div>
										
									</div>
								</td>
								
								<td><div
											class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
									ng-if="row.expense=='ED038'"		>
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="chargesInfo(row)"
												data-toggle="tooltip" data-original-title="Info" tooltip></i>
										</div>
										
										
									<div
											class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
									ng-if="row.expenseType=='EC001' && row.tcAmount > 0"		>
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="exportPortTariff()"
												data-toggle="tooltip" data-original-title="Port Tariff Details" tooltip></i>
												 <a id="tbPortExcelExport" style="display: none" href={{disbursementAccount.filePath}} download={{disbursementAccount.fileName}}></a>
 											<!-- <a id="tbPortExcelExport" style="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a> -->
										</div>
								</td>
								
								<td class="" ng-if='disbursementAccount.postpone'><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.postponed" 
										ng-click="selectpostponed(row.postponed,trIndex)" 
										>
										<i></i> </label></td>


								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="remarks{{trIndex}}"
												name="remarks{{trIndex}}" data-ng-model="row.remarks" ng-disabled="row.rowDisabled"/>
										</div>
									</div>
								</td>


									
								
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-center" style="width: 70px;"
												id="daCode{{trIndex}}" ng-model="row.daCode"
												form-name="disbursementAccountForm"
												name="daCode{{trIndex}}"
												ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(daCode)'}}"
												ng-disabled="true">
										</div>
									</div>
								</td>
								
								<!-- <td class="" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'"><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.autoEntry">
										<i></i> </label></td> -->
										
							<td class="" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'">
							<selectivity list="autoEntryList" 
										property="row.autoEntry"
										ng-model="row.autoEntry" 
										
										friendly-name="Port" form-name="disbursementAccountForm"></selectivity>
							</td>
							
							
							</tr>
<!-- 																			ng-click="exportPortTariff(row)"
 -->							
							<!-- && row.expenseType!='EC005'	ng-show="disbursementAccount.indiaPort &&  (disbursementAccount.portCode.indexOf('INTUT')>0 || disbursementAccount.portCode.indexOf('INKRI')>0 || disbursementAccount.portCode.indexOf('ADANI')>0 || disbursementAccount.portCode.indexOf('IMICT')>0 || disbursementAccount.portCode.indexOf('INPAV')>0 || disbursementAccount.portCode.indexOf('INHZA')>0)"
							 disbursementAccount.indiaPort -->
							<tr
								ng-show="(row.chargeExpType =='TERMINAL/CONTAINER' && row.expenseType =='EC001' && row.serviceTaxFlag && disbursementAccount.indiaPort && (disbursementAccount.portCode.indexOf('INCOK')>0  || disbursementAccount.portCode.indexOf('INTUT')>0 || disbursementAccount.portCode.indexOf('INKRI')>0 || disbursementAccount.portCode.indexOf('ADANI')>0 || disbursementAccount.portCode.indexOf('INPAV')>0 || disbursementAccount.portCode.indexOf('INHZA')>0) ) ">
<td></td>
								<!-- <td ng-if="row.expenseType!='EC005'"><label
									class="i-checks m-b-none"></label> <label class="i-checks">
										<input type="checkbox" class="checkbox style-0"
										checked="checked" ng-false-value="'N'" ng-true-value="'Y'"
										name="chkIndTax" id="chkIndTax" ng-model="row.chkIndTax"
										ng-click="chkIndTax(row)"> <i></i>
								</label></td> -->

								<td colspan="1" ng-if="!isGST && row.expenseType!='EC005'">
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


								<td colspan="2" ng-if="!isGST && row.expenseType!='EC005'">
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
								<td colspan="2" ng-if="!isGST && row.expenseType!='EC005'">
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
								<td ng-if="isGST && row.expenseType!='EC005'">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Tax</label>
										<div class="col-md-3">
											<!-- <label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterState" ng-model="row.isInterState"
												ng-click="chkIndTax(row)" ng-disabled="row.status=='A'">
												<i></i></label> -->
										</div>
									</div>
								</td>
								
								
								<!-- <td colspan="2"
									ng-if="isGST && row.isInterState && row.expenseType!='EC005'">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST" name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<!-- <td colspan="2"
									ng-if="isGST && row.isInterState && row.expenseType!='EC005'"></td> -->
								<!-- <td colspan="2"
									ng-if="isGST && !row.isInterState && row.expenseType!='EC005'">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td> -->
								<td colspan="2"
									ng-if="isGST && !row.isInterState && row.expenseType!='EC005'">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
								<td></td>
								
								<!-- <td ng-if="row.expenseType!='EC005'"></td> -->
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTax | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTax | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
							</tr>

							<tr
								ng-show="(row.serviceTaxFlag && disbursementAccount.indiaPort && (disbursementAccount.portCode.indexOf('INCOK')<0  && disbursementAccount.portCode.indexOf('INTUT')<0 && disbursementAccount.portCode.indexOf('INKRI')<0 && disbursementAccount.portCode.indexOf('ADANI')<0  && disbursementAccount.portCode.indexOf('INPAV')<0 && disbursementAccount.portCode.indexOf('INHZA')<0 )   && row.chargeExpType =='TERMINAL/CONTAINER' && row.expenseType =='EC001') 
								">
<td></td>
								<!-- <td><label class="i-checks m-b-none"></label> <label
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
										<label class="col-md-9 control-label">Tax</label>
										<div class="col-md-3">
											<!-- <label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterState" ng-model="row.isInterState"
												ng-click="chkIndTax(row)" ng-disabled="row.status=='A'">
												<i></i></label> -->
										</div>
									</div>
								</td>
								
								<!-- <td colspan="2" ng-if="isGST && row.isInterState">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST" name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<!-- <td colspan="2" ng-if="isGST && row.isInterState"></td> -->
								<!-- <td colspan="2" >
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td> -->
								<td colspan="2" ng-if="isGST && !row.isInterState"></td>
								<td></td>
								<!-- <td colspan="2" >
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" />
										</div>
									</div>
								</td> -->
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
						
						
						<!--  ADDED BY SUGAND BINDING OPERATION EXPENSES IN TO TERMINAL/CONTAINER CHARGES -->
						
						<tbody
							ng-repeat="(trIndex, rowOpr) in disbursementAccount.operationtables"
							ng-controller="tableCtrl">
							<tr ng-if="(rowOpr.tcAmountOpr > 0) || ((disbursementAccount.portCode.indexOf('KICT')>0 || disbursementAccount.portCode.indexOf('PICT')>0 || disbursementAccount.portCode.indexOf('KGTL')>0 || disbursementAccount.portCode.indexOf('SAPT')>0) && rowOpr.expenseTypeOpr=='EC010')">

								<td class=""><label class="i-checks m-b-none"> <input
										type="checkbox" name="post[]" ng-model="rowOpr.select"
											ng-disabled="rowOpr.rowoprDisabled" ng-click="selectoneOpr(rowOpr.select,trIndex)"
										> <i></i>
								</label></td>

								

								<!-- <td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select"
										ng-disabled="row.status=='A'"><i></i></label></td> -->
								<!--   <td><label class="m-b-none" ng-model="row.siNo">{{row.siNo}}</label></td> -->
								<!-- <td>
          <selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
         </td> -->
								<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqIdOpr{{trIndex}}" name="dtlSeqIdOpr{{trIndex}}"
												data-ng-model="rowOpr.dtlSeqIdOpr"
												ng-disabled="(rowOpr.status=='A') || rowOpr.rowoprDisabled" />
										</div>
									</div>
								</td>



								<!-- <td><selectivity list="OperationexpenseTypeList"
										property="rowOpr.expenseTypeOpr"
										id="expenseTypeOpr{{trIndex}}" object="tempDropDownObj"
										disabled="rowOpr.isDisabled || rowOpr.status=='A' || rowOpr.rowoprDisabled">
									ng-model="row.expenseType" name ="expenseType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense Type)'}}" form-name = "disbursementAccountForm"></selectivity></td> -->



								<td ng-if="isEdit!='true'" class="expense-cell"><selectivity
										list="expenseListOpr" property="rowOpr.expenseOpr"
										ng-if="isExpSelOpr" id="expenseOpr{{trIndex}}"
										disabled="rowOpr.isDisabled || rowOpr.statusOpr=='A' || rowOpr.rowoprDisabled">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity> <input
									type="text" class="form-control input-sm" ng-if="isExpTextOpr"
									id="refIdOpr{{trIndex}}" name="refIdOpr{{trIndex}}"
									data-ng-model="rowOpr.expenseOpr" disabled /></td>

								<td ng-if="isEdit=='true'"><input type="text"
									class="form-control input-sm" id="shortDetail{{trIndex}}"
									name="shortDetail{{trIndex}}"
									data-ng-model="rowOpr.shortDetail" disabled /></td>




								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="invoiceNoOpr{{trIndex}}"
												name="invoiceNoOpr{{trIndex}}"
												data-ng-model="rowOpr.invoiceNoOpr"
												ng-disabled="(rowOpr.status=='A') || rowOpr.rowoprDisabled" />
										</div>
									</div>
								</td>
								<td
									ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'"><selectivity
										list="vendorList" property="rowOpr.vendorCodeOpr"
										ng-model="rowOpr.vendorCodeOpr" id="supplier_id{{trIndex}}"
										name="supplier_id{{trIndex}}"
										friendly-name="{ 'Row' + $index +
									'supplier)'}}"
										form-name="disbursementAccountForm"></selectivity></td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											&nbsp;&nbsp;{{rowOpr.currencyOpr}}
											<!--  <selectivity list="currencyList" property="row.currencyOpr" id="currencyOpr{{trIndex}}" object="currency" name="currencyOpr{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currencyOpr" property="row.currencyOpr" form-name = "disbursementAccountForm"></selectivity>  -->
										</div>
									</div>
								</td>


								<td>
									<div class="row">

									

										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="exchangeRateOpr{{trIndex}}"
												ng-model="rowOpr.exchangeRateOpr"
												ng-blur="amountCalculationexchangeValOpr(rowOpr.exchangeRateOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												name="exchangeRateOpr{{trIndex}}"
												ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
												friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}"
												ng-disabled="(rowOpr.statusOpr=='A') || rowOpr.rowoprDisabled">
										</div>
									</div>
								</td>




								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmountOpr{{trIndex}}"
												name="tcAmountOpr{{trIndex}}"
												ng-model="rowOpr.actualtcAmountOpr"
												ng-blur="actualamountCalculationTCTableCondOpr(rowOpr.actualtcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$" step="0.01"
												ng-disabled="rowOpr.rowoprDisabled"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmountOpr{{trIndex}}"
												ng-model="rowOpr.actualbcAmountOpr"
												name="actualbcAmountOpr{{trIndex}}"
												ng-blur="actualamountCalculationBCTableCondOpr(rowOpr.actualbcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$" step="0.01"
												ng-disabled="rowOpr.rowoprDisabled"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}">
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmountOpr{{trIndex}}" ng-model="rowOpr.tcAmountOpr | number:2"
												name="tcAmountOpr{{trIndex}}" ng-disabled="true"
												ng-keyup="totalbcamountCalculation(rowOpr.tcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$" step="0.01"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="bcAmountOpr{{trIndex}}" ng-model="rowOpr.bcAmountOpr | number:2"
												name="bcAmountOpr{{trIndex}}" ng-disabled="true"
												ng-keyup="amountCalculationBCTableOpr(rowOpr.bcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
										</div>
									</div>
								</td>
								
								
							
								
								<!-- <td>
								<div class="col-md-5">
								<button class="btn btn-success" id="refreshBt" ng-model="refreshbt"
								type="button"
								ng-click="refresh(disbursementAccountForm,disbursementAccount)"
								ng-if="isEdit!='true'">
								<i class="fa fa-plus"></i>Refresh
							</button>
								</div>
                             </td> -->
                             
                             
                             
                             <!-- <td>
                             <div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
                             ng-if="(rowOpr.expenseTypeOpr=='EC009' && rowOpr.tcAmountOpr > 0)">
                             <i class="fa fa-refresh text-primary" style="color:red"
							style="cursor: pointer;"  ng-click="refershdata()"
							data-toggle="tooltip" data-original-title="Refresh" tooltip></i>
                             <button type="button" class="btn btn-danger" ng-click="refershdata()">
                           <i class="fa fa-refresh"></i>
                              </button>
                             </div>
                             </td> -->
                             
								<td><div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
											ng-if="((rowOpr.expenseTypeOpr=='EC008' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC009' && rowOpr.tcAmountOpr > 0) ||
												   (rowOpr.expenseTypeOpr=='EC014' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC013' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC015' && rowOpr.tcAmountOpr > 0) ||
												   (rowOpr.expenseTypeOpr=='EC012' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC017' && rowOpr.tcAmountOpr > 0)) || (rowOpr.expenseTypeOpr=='EC019' && rowOpr.tcAmountOpr > 0)|| 
												   (rowOpr.expenseTypeOpr=='EC022' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC024' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC025' && rowOpr.tcAmountOpr > 0) ||
												   (rowOpr.expenseTypeOpr=='EC028' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC030' && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC033' && rowOpr.tcAmountOpr > 0)">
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
								</td>
								
								<td ng-if="((rowOpr.expenseTypeOpr=='EC015' && (disbursementAccount.portCode.indexOf('KRPUS')>0 || disbursementAccount.portCode.indexOf('KRKAN')>0) && rowOpr.tcAmountOpr > 0) || (rowOpr.expenseTypeOpr=='EC019' && (disbursementAccount.portCode.indexOf('KRPUS')>0 || disbursementAccount.portCode.indexOf('KRKAN')>0) && rowOpr.tcAmountOpr > 0) || 
												   (rowOpr.expenseTypeOpr=='EC013' && (disbursementAccount.portCode.indexOf('KRPUS')>0 || disbursementAccount.portCode.indexOf('KRKAN')>0) && rowOpr.tcAmountOpr > 0) || 
												   (rowOpr.expenseTypeOpr=='EC012' && (disbursementAccount.portCode.indexOf('CNSHA')>0 || disbursementAccount.portCode.indexOf('CNNGB')>0 || disbursementAccount.portCode.indexOf('CNSHK')>0
												   || disbursementAccount.portCode.indexOf('CNTAO')>0	|| disbursementAccount.portCode.indexOf('CNXMN')>0 || disbursementAccount.portCode.indexOf('CNDCB')>0) && rowOpr.tcAmountOpr > 0))"><div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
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
										
								</td>
								
								<td class="" ng-if='disbursementAccount.postpone'><label class="i-checks m-b-none"> <input
										type="checkbox" name="post[]" ng-model="rowOpr.postponed"
											ng-disabled="rowOpr.rowoprDisabled"
										ng-click="selectoneOprPostponed(rowOpr.postponed,trIndex)"> <i></i>
								</label></td>
								
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="remarksOpr{{trIndex}}"
												name="remarksNoOpr{{trIndex}}"
												data-ng-model="rowOpr.remarksOpr"
												ng-disabled="(rowOpr.status=='A') || rowOpr.rowoprDisabled" />
										</div>
									</div>
								</td>
								
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-center" style="width: 70px;"
												maxlength="200" id="daCodeOpr{{trIndex}}"
												name="daCodeOpr{{trIndex}}"
												data-ng-model="rowOpr.daCodeOpr"
												ng-disabled="true" />
										</div>
									</div>
								</td>

								<!-- <td class="" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'"><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="rowOpr.autoEntryOpr">
										<i></i> </label></td> -->
										
										
									<td class="" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'">
									<selectivity list="autoEntryList" 
										property="rowOpr.autoEntryOpr"
										ng-model="rowOpr.autoEntryOpr" 
										
										friendly-name="Port" form-name="disbursementAccountForm"></selectivity>
									</td>
							</tr>
							
							
							<!-- disbursementAccount.indiaPort -->
							<tr ng-show="disbursementAccount.indiaPort" ng-if="rowOpr.tcAmountOpr > 0 && (disbursementAccount.portCode.indexOf('INCOK')<0 && disbursementAccount.portCode.indexOf('INIXY')<0 && disbursementAccount.portCode.indexOf('INTUT')<0 && disbursementAccount.portCode.indexOf('INKRI')<0 && disbursementAccount.portCode.indexOf('ADANI')<0 && disbursementAccount.portCode.indexOf('IMICT')<0 && disbursementAccount.portCode.indexOf('INPAV')<0 && disbursementAccount.portCode.indexOf('INHZA')<0)">

								<td><label class="i-checks m-b-none"></label><label
									class="i-checks"> <input type="checkbox"
										class="checkbox style-0" checked="checked"
										ng-false-value="'N'" ng-true-value="'Y'" name="chkIndTaxOpr"
										id="chkIndTaxOpr" ng-model="rowOpr.chkIndTaxOpr"
										ng-change="chkIndTaxOpr(rowOpr)"> <i></i></label></td>

								<td colspan="1" ng-if="!isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">Ser.Tax-14% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												id="serviceTaxOpr{{trIndex}}"
												ng-model="rowOpr.serviceTaxOpr" name="serviceTaxOpr"
												ng-disabled="true"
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
												ng-model="row.krishiKalyanTaxOpr"
												name="krishiKalyanTaxOpr{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								<td ng-if="isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Is Inter-State </label>
										<div class="col-md-3">
											<label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterState" ng-model="rowOpr.isInterStateOpr"
												ng-change="chkIndTaxOpr(rowOpr)"
												ng-disabled="rowOpr.status=='A'"> <i></i></label>
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && rowOpr.isInterStateOpr">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.iGSTOpr" name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && rowOpr.isInterStateOpr"></td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> SGST - 9% </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.sGSTOpr" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> CGST - 9% </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.cGSTOpr" name="cGSTOpr" ng-disabled="true"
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
										<div class="col-xs-19">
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
											<label class="col-md-13 control-label" >GST Total</label>
											<!-- <label ng-if="disbursementAccount.uaeport" class="col-md-13 control-label" >VAT Total</label> -->	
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
										<div class="col-xs-17">
											<label class="col-md-13 control-label" >Terminal Total with GST</label>
											<!-- <label ng-if="disbursementAccount.uaeport" class="col-md-13 control-label" >Terminal Total with VAT</label>	 -->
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
						
						<!-- END -->
						
						
						<!-- OTHER CHARGES BY SUGAND -->
						<th style="background-color:lightblue;text-align: center;" colspan="14">OTHER CHARGES</th>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables"
							ng-controller="tableCtrl">
							<tr ng-if=" row.chargeExpType =='OTHER EXPENSES' && row.expenseType =='EC001'">

								<td class=""><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.select"
										ng-disabled="row.rowDisabled" ng-click="selectone(row,trIndex)" 
										ng-keyup="totalAmtCalc(row,trIndex)">
										<i></i> </label></td>
										
									



								
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqId{{trIndex}}" name="dtlSeqId{{trIndex}}"
												data-ng-model="row.dtlSeqId" ng-disabled="row.status=='A'" />
										</div>
									</div>
								</td>



								
								<td class="expense-cell"><selectivity list="expenseList" property="row.expense"
										ng-if="isExpSel" id="expense{{trIndex}}"
										object="tempDropDownObj"
										disabled="row.isDisabled || row.status=='A'">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity> <input
									type="text" class="form-control input-sm" ng-if="isExpText"
									id="refId{{trIndex}}" name="refId{{trIndex}}"
									data-ng-model="row.expense" disabled /></td>




								
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="invoiceNo{{trIndex}}"
												name="invoiceNo{{trIndex}}" data-ng-model="row.invoiceNo"
												ng-disabled="(row.status=='A') || row.rowDisabled" />
										</div>
									</div>
								</td>
								
								<td ng-if="row.expenseType =='EC001' && (disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004')"><selectivity list="vendorList"
										property="row.vendorCode" 
										id="vendorCode{{trIndex}}"
										>
									ng-model="row.vendorCode" name ="vendorCode{{trIndex}}"
									friendly-name="{{ 'Row' + $index +
									'vendor Code)'}}" form-name = "disbursementAccountForm"></selectivity></td>


								<td ng-if="row.expenseType !='EC001' && (disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004')">
								
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="vendorCode{{trIndex}}"
												name="vendorCode{{trIndex}}" data-ng-model="row.vendorCode"
												disabled />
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
												friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}"
												ng-disabled="(row.status=='A') || row.rowDisabled">
										</div>
									</div>
								</td>




								<td ng-if="row.expenseType!='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmount{{trIndex}}" ng-model="row.actualtcAmount"
												name="tcAmount{{trIndex}}" disabled
												ng-keyup="actualamountCalculationTCTable(row.actualtcAmount,trIndex,row)"
												ng-blur="actualamountCalculationTCTableCond(row.actualtcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}"
												>
												
										</div>
									</div>
								</td>

								<td ng-if="row.expenseType=='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmount{{trIndex}}" ng-model="row.actualtcAmount"
												name="tcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationTCTable(row.actualtcAmount,trIndex,row)"
												ng-blur="actualamountCalculationTCTableCond(row.actualtcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}"
												ng-disabled="row.rowDisabled">
										</div>
									</div>
								</td>

								<td ng-if="row.expenseType!='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmount{{trIndex}}" ng-model="row.actualbcAmount"
												name="actualbcAmount{{trIndex}}" disabled
												ng-keyup="actualamountCalculationBCTable(row.actualbcAmount,trIndex,row)"
												ng-blur="actualamountCalculationBCTableCond(row.actualbcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}"
												>
										</div>
									</div>
								</td>



								<td ng-if="row.expenseType=='EC001'">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmount{{trIndex}}" ng-model="row.actualbcAmount"
												name="actualbcAmount{{trIndex}}"
												ng-keyup="actualamountCalculationBCTable(row.actualbcAmount,trIndex,row)"
												ng-blur="actualamountCalculationBCTableCond(row.actualbcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}"
												ng-disabled="row.rowDisabled">
										</div>
									</div>
								</td>







								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmount{{trIndex}}" ng-model="row.tcAmount | number:2"
												name="tcAmount{{trIndex}}"
												ng-disabled="row.isDisabled || row.status=='A'"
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
												name="bcAmount{{trIndex}}"
												ng-disabled="row.isDisabled || row.status=='A'"
												ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="required" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" readOnly>
										</div>
										
									</div>
								</td>
								
								<td><div
											class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
									ng-if="row.expense=='ED038'"		>
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="chargesInfo(row)"
												data-toggle="tooltip" data-original-title="Info" tooltip></i>
										</div>
										
										
									<div
											class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
									ng-if="row.expenseType=='EC001' && row.tcAmount > 0"		>
											<i class="fa fa-info-circle text-primary"
												style="cursor: pointer;" ng-click="exportPortTariff()"
												data-toggle="tooltip" data-original-title="Port Tariff Details" tooltip></i>
												 <a id="tbPortExcelExport" style="display: none" href={{disbursementAccount.filePath}} download={{disbursementAccount.fileName}}></a>
 											<!-- <a id="tbPortExcelExport" style="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a> -->
										</div>
								</td>

	<td class="" ng-if='disbursementAccount.postpone'><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.postponed" 
										ng-click="selectpostponed(row.postponed,trIndex)" 
										>
										<i></i> </label></td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="remarks{{trIndex}}"
												name="remarks{{trIndex}}" data-ng-model="row.remarks" ng-disabled="row.rowDisabled"/>
										</div>
									</div>
								</td>


									
								
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-center" style="width: 70px;"
												id="daCode{{trIndex}}" ng-model="row.daCode"
												form-name="disbursementAccountForm"
												name="daCode{{trIndex}}"
												ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(daCode)'}}"
												ng-disabled="true">
										</div>
									</div>
								</td>
								
								<!-- <td class="" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'"><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.autoEntry">
										<i></i> </label></td> -->
										
							<td class="" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'">
							<selectivity list="autoEntryList" 
										property="row.autoEntry"
										ng-model="row.autoEntry" 
										
										friendly-name="Port" form-name="disbursementAccountForm"></selectivity>
							</td>
							
							
							</tr>
<!-- 																			ng-click="exportPortTariff(row)"
 -->							
							<!-- && row.expenseType!='EC005'	ng-show="disbursementAccount.indiaPort &&  (disbursementAccount.portCode.indexOf('INTUT')>0 || disbursementAccount.portCode.indexOf('INKRI')>0 || disbursementAccount.portCode.indexOf('ADANI')>0 || disbursementAccount.portCode.indexOf('IMICT')>0 || disbursementAccount.portCode.indexOf('INPAV')>0 || disbursementAccount.portCode.indexOf('INHZA')>0)"
							 disbursementAccount.indiaPort -->
							<tr
								ng-show="(row.chargeExpType =='OTHER EXPENSES' && row.expenseType =='EC001' && row.serviceTaxFlag && disbursementAccount.indiaPort && (disbursementAccount.portCode.indexOf('INCOK')>0  || disbursementAccount.portCode.indexOf('INTUT')>0 || disbursementAccount.portCode.indexOf('INKRI')>0 || disbursementAccount.portCode.indexOf('ADANI')>0 || disbursementAccount.portCode.indexOf('INPAV')>0 || disbursementAccount.portCode.indexOf('INHZA')>0) )">
<td></td>
								<!-- <td ng-if="row.expenseType!='EC005'"><label
									class="i-checks m-b-none"></label> <label class="i-checks">
										<input type="checkbox" class="checkbox style-0"
										checked="checked" ng-false-value="'N'" ng-true-value="'Y'"
										name="chkIndTax" id="chkIndTax" ng-model="row.chkIndTax"
										ng-click="chkIndTax(row)"> <i></i>
								</label></td> -->

								<td colspan="1" ng-if="!isGST && row.expenseType!='EC005'">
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


								<td colspan="2" ng-if="!isGST && row.expenseType!='EC005'">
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
								<td colspan="2" ng-if="!isGST && row.expenseType!='EC005'">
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
								<td ng-if="isGST && row.expenseType!='EC005'">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Tax</label>
										<div class="col-md-3">
											<!-- <label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterState" ng-model="row.isInterState"
												ng-click="chkIndTax(row)" ng-disabled="row.status=='A'">
												<i></i></label> -->
										</div>
									</div>
								</td>
								
								
								<!-- <td colspan="2"
									ng-if="isGST && row.isInterState && row.expenseType!='EC005'">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST" name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<!-- <td colspan="2"
									ng-if="isGST && row.isInterState && row.expenseType!='EC005'"></td> -->
								<!-- <td colspan="2"
									ng-if="isGST && !row.isInterState && row.expenseType!='EC005'">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td> -->
								<td colspan="2"
									ng-if="isGST && !row.isInterState && row.expenseType!='EC005'">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
								<td></td>
								
								<!-- <td ng-if="row.expenseType!='EC005'"></td> -->
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTax | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTax | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp | number:2"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td ng-if="row.expenseType!='EC005'">
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp | number:2"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
							</tr>

							<tr
								ng-show="(row.serviceTaxFlag && disbursementAccount.indiaPort && (disbursementAccount.portCode.indexOf('INCOK')<0  && disbursementAccount.portCode.indexOf('INTUT')<0 && disbursementAccount.portCode.indexOf('INKRI')<0 && disbursementAccount.portCode.indexOf('ADANI')<0  && disbursementAccount.portCode.indexOf('INPAV')<0 && disbursementAccount.portCode.indexOf('INHZA')<0 )   && row.chargeExpType =='OTHER EXPENSES' && row.expenseType =='EC001') 
								|| (disbursementAccount.uaeport && row.serviceTaxFlag  && row.chargeExpType =='OTHER EXPENSES' && row.expenseType =='EC001')">
<td></td>
								<!-- <td><label class="i-checks m-b-none"></label> <label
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
										<label class="col-md-9 control-label">Tax</label>
										<div class="col-md-3">
											<!-- <label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterState" ng-model="row.isInterState"
												ng-click="chkIndTax(row)" ng-disabled="row.status=='A'">
												<i></i></label> -->
										</div>
									</div>
								</td>
								
								<!-- <td colspan="2" ng-if="isGST && row.isInterState">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST" name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<!-- <td colspan="2" ng-if="isGST && row.isInterState"></td> -->
								<!-- <td colspan="2" >
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td> -->
								<td colspan="2" ng-if="isGST && !row.isInterState"></td>
								<td></td>
								<!-- <td colspan="2" >
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" />
										</div>
									</div>
								</td> -->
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
						
						<tbody>
							
							<!-- OTHER TOTAL -->
							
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
											<label class="col-md-13 control-label" >GST Total</label>
											<!-- <label ng-if="disbursementAccount.uaeport" class="col-md-13 control-label" >VAT Total</label> -->	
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
										<div class="col-xs-17">
											<label  class="col-md-13 control-label" >Other Total with GST </label>
											<!-- <label ng-if="disbursementAccount.uaeport" class="col-md-13 control-label" >Other Total with VAT </label> -->	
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
						
						<!-- END -->
					</table>
					<!-- 					<div class="table-responsive"> -->
					<!-- 						<div class="padding-right-5"> -->
					<!-- 							<div class="col-md-4" -->
					<!-- 								ng-if="disbursementAccount.companyCode!='C0001'"> -->
					<!-- 								<button ng-click="addRow(disbursementAccount.credittables)" -->
					<!-- 									class="btn btn-sm btn-info" tooltip="Add Row" type="button"> -->
					<!-- 									<i class="fa fa-plus"></i> -->
					<!-- 								</button> -->
					<!-- 								<button ng-click="removeRow(disbursementAccount.credittables)" -->
					<!-- 									class="btn btn-sm btn-danger" type="button" tooltip="Delete"> -->
					<!-- 									<i class="fa  fa-trash-o"></i> -->
					<!-- 								</button> -->
					<!-- 							</div> -->
					<!-- 							<div class="col-md-8" -->
					<!-- 								ng-if="disbursementAccount.companyCode!='C0001'"> -->
					<!-- 								<div class="form-group"> -->
					<!-- 									<label class="col-md-6 control-label">Total </label> -->
					<!-- 									<div class="col-md-3"> -->
					<!-- 										<input type="text" class="form-control input-sm text-right" -->
					<!-- 											ng-model="disbursementAccount.totalTCAmount" readonly -->
					<!-- 											name="TC Total" placeholder="0.0"> -->
					<!-- 									</div> -->
					<!-- 									<div class="col-md-3"> -->
					<!-- 										<input type="text" class="form-control input-sm text-right" -->
					<!-- 											ng-model="disbursementAccount.totalBCAmount" readonly -->
					<!-- 											name="BC Total" placeholder="0.0"> -->
					<!-- 									</div> -->
					<!-- 								</div> -->
					<!-- 							</div> -->
					<!-- 						</div> -->
					<!-- 					</div> -->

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
						<div class="form-group" style="margin-right: 96px;">
							<label class="col-md-7 control-label" >Total </label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalActualTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 13px;"
									ng-model="disbursementAccount.totalActualBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 20px;"
									ng-model="disbursementAccount.totalTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 27px;"
									ng-model="disbursementAccount.totalBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>


						</div>

					</div> -->

					<%-- <table class="table table-striped b-t b-light">
						<thead>



							<!-- 							<tr ng-if="disbursementAccount.companyCode!='C0001'"> -->

							<!-- 								<th colspan=7></th> -->

							<!-- 								<th colspan=2 class="text-center">As Per System</th> -->

							<!-- 							</tr> -->



							<tr>

								<th colspan=6></th>
								<th colspan=2 class="text-center">Actual</th>
								<th colspan=2 class="text-center">As Per System</th>
								<th colspan=4></th>
								
							</tr>

							<tr>
								<th colspan=1 class="width_1"><label
									class="i-checks m-b-none"> <input type="checkbox"
										name="post[]" ng-model="selectallOpr"
										ng-click="selectAllOpr(selectallOpr)"> <i></i>
								</label></th>
								
								<!-- <th colspan=1  class="width_1 text-center">SI.No</th> -->
								<!-- <th colspan=1 class="width_13 text-center">Operation
									Expense Type</label>
								</th> -->
								<th colspan=1 class="width_13 text-center">Expense</label></th>
								
								<th colspan=1 class="width_10 text-center">Invoice No.</th>
								<th colspan=1 class="width_10 text-center"
									ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'">Vendor</th>
								
								<th colspan=1 class=" width_8 text-center">Currency</label></th>
								<th colspan=1 class=" width_6 text-center">Rate</label></th>






								<th colspan=1 class="width_8 text-center">TC Amt</th>
								<th colspan=1 class="width_8 text-center">BC Amt</th>



								<th colspan=1 class="width_8 text-center">TC Amt</label></th>
								<th colspan=1 class="width_8 text-center">BC Amt</label></th>
								<th colspan=1 class="width_2 text-center"></label></th>
								<th colspan=1 class="width_2 text-center"></label></th>
								<th colspan=1 class="width_13" ng-if='disbursementAccount.postpone'><label
									class="i-checks m-b-none"> <input type="checkbox"
										name="post[]" ng-model="selectallOprpostponed"
										ng-click="selectAllOprPostponed(selectallOprpostponed)"> <i></i>
								</label> Postpone</th>
								<th colspan=1 class="width_8 text-center">Remarks</label></th>
								<th colspan=1 class="width_2 text-center">DA Code</label></th>
								<th colspan=1 class="width_3 text-center" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'">Auto Entry<span style="color: red;">*</span></label></th>
								
							</tr>
						</thead>
						<tbody
							ng-repeat="(trIndex, rowOpr) in disbursementAccount.operationtables"
							ng-controller="tableCtrl">
							<tr ng-if="(rowOpr.tcAmountOpr > 0) || ((disbursementAccount.portCode.indexOf('KICT')>0 || disbursementAccount.portCode.indexOf('PICT')>0 || disbursementAccount.portCode.indexOf('KGTL')>0 || disbursementAccount.portCode.indexOf('SAPT')>0) && rowOpr.expenseTypeOpr=='EC010')">

								<td class=""><label class="i-checks m-b-none"> <input
										type="checkbox" name="post[]" ng-model="rowOpr.select"
											ng-disabled="rowOpr.rowoprDisabled" ng-click="selectoneOpr(rowOpr.select,trIndex)"
										> <i></i>
								</label></td>

								

								<!-- <td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select"
										ng-disabled="row.status=='A'"><i></i></label></td> -->
								<!--   <td><label class="m-b-none" ng-model="row.siNo">{{row.siNo}}</label></td> -->
								<!-- <td>
          <selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
         </td> -->
								<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqIdOpr{{trIndex}}" name="dtlSeqIdOpr{{trIndex}}"
												data-ng-model="rowOpr.dtlSeqIdOpr"
												ng-disabled="(rowOpr.status=='A') || rowOpr.rowoprDisabled" />
										</div>
									</div>
								</td>



								<!-- <td><selectivity list="OperationexpenseTypeList"
										property="rowOpr.expenseTypeOpr"
										id="expenseTypeOpr{{trIndex}}" object="tempDropDownObj"
										disabled="rowOpr.isDisabled || rowOpr.status=='A' || rowOpr.rowoprDisabled">
									ng-model="row.expenseType" name ="expenseType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense Type)'}}" form-name = "disbursementAccountForm"></selectivity></td> -->



								<td ng-if="isEdit!='true'" class="expense-cell"><selectivity
										list="expenseListOpr" property="rowOpr.expenseOpr"
										ng-if="isExpSelOpr" id="expenseOpr{{trIndex}}"
										disabled="rowOpr.isDisabled || rowOpr.statusOpr=='A' || rowOpr.rowoprDisabled">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}" form-name = "disbursementAccountForm"></selectivity> <input
									type="text" class="form-control input-sm" ng-if="isExpTextOpr"
									id="refIdOpr{{trIndex}}" name="refIdOpr{{trIndex}}"
									data-ng-model="rowOpr.expenseOpr" disabled /></td>

								<td ng-if="isEdit=='true'"><input type="text"
									class="form-control input-sm" id="shortDetail{{trIndex}}"
									name="shortDetail{{trIndex}}"
									data-ng-model="rowOpr.shortDetail" disabled /></td>




								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="invoiceNoOpr{{trIndex}}"
												name="invoiceNoOpr{{trIndex}}"
												data-ng-model="rowOpr.invoiceNoOpr"
												ng-disabled="(rowOpr.status=='A') || rowOpr.rowoprDisabled" />
										</div>
									</div>
								</td>
								<td
									ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'"><selectivity
										list="vendorList" property="rowOpr.vendorCodeOpr"
										ng-model="rowOpr.vendorCodeOpr" id="supplier_id{{trIndex}}"
										name="supplier_id{{trIndex}}"
										friendly-name="{ 'Row' + $index +
									'supplier)'}}"
										form-name="disbursementAccountForm"></selectivity></td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											&nbsp;&nbsp;{{rowOpr.currencyOpr}}
											<!--  <selectivity list="currencyList" property="row.currencyOpr" id="currencyOpr{{trIndex}}" object="currency" name="currencyOpr{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currencyOpr" property="row.currencyOpr" form-name = "disbursementAccountForm"></selectivity>  -->
										</div>
									</div>
								</td>


								<td>
									<div class="row">

									

										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="exchangeRateOpr{{trIndex}}"
												ng-model="rowOpr.exchangeRateOpr"
												ng-blur="amountCalculationexchangeValOpr(rowOpr.exchangeRateOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												name="exchangeRateOpr{{trIndex}}"
												ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
												friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}"
												ng-disabled="(rowOpr.statusOpr=='A') || rowOpr.rowoprDisabled">
										</div>
									</div>
								</td>




								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualtcAmountOpr{{trIndex}}"
												name="tcAmountOpr{{trIndex}}"
												ng-model="rowOpr.actualtcAmountOpr"
												ng-blur="actualamountCalculationTCTableCondOpr(rowOpr.actualtcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$" step="0.01"
												ng-disabled="rowOpr.rowoprDisabled"
												friendly-name="{{ 'Row' + $index + '(Actual TC Amount)'}}" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualbcAmountOpr{{trIndex}}"
												ng-model="rowOpr.actualbcAmountOpr"
												name="actualbcAmountOpr{{trIndex}}"
												ng-blur="actualamountCalculationBCTableCondOpr(rowOpr.actualbcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$" step="0.01"
												ng-disabled="rowOpr.rowoprDisabled"
												friendly-name="{{ 'Row' + $index + '(Actual BC Amount)'}}">
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="tcAmountOpr{{trIndex}}" ng-model="rowOpr.tcAmountOpr | number:2"
												name="tcAmountOpr{{trIndex}}" ng-disabled="true"
												ng-keyup="totalbcamountCalculation(rowOpr.tcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$" step="0.01"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="bcAmountOpr{{trIndex}}" ng-model="rowOpr.bcAmountOpr | number:2"
												name="bcAmountOpr{{trIndex}}" ng-disabled="true"
												ng-keyup="amountCalculationBCTableOpr(rowOpr.bcAmountOpr,trIndex,rowOpr)"
												form-name="disbursementAccountForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$" step="0.01"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
										</div>
									</div>
								</td>
								
								
							
								
								<!-- <td>
								<div class="col-md-5">
								<button class="btn btn-success" id="refreshBt" ng-model="refreshbt"
								type="button"
								ng-click="refresh(disbursementAccountForm,disbursementAccount)"
								ng-if="isEdit!='true'">
								<i class="fa fa-plus"></i>Refresh
							</button>
								</div>
                             </td> -->
                             
                             
                             
                             <!-- <td>
                             <div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
                             ng-if="(rowOpr.expenseTypeOpr=='EC009' && rowOpr.tcAmountOpr > 0)">
                             <i class="fa fa-refresh text-primary" style="color:red"
							style="cursor: pointer;"  ng-click="refershdata()"
							data-toggle="tooltip" data-original-title="Refresh" tooltip></i>
                             <button type="button" class="btn btn-danger" ng-click="refershdata()">
                           <i class="fa fa-refresh"></i>
                              </button>
                             </div>
                             </td> -->
                             
								<td><div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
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
								</td>
								
								<td><div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" 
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
										
								</td>
								
								<td class="" ng-if='disbursementAccount.postpone'><label class="i-checks m-b-none"> <input
										type="checkbox" name="post[]" ng-model="rowOpr.postponed"
											ng-disabled="rowOpr.rowoprDisabled"
										ng-click="selectoneOprPostponed(rowOpr.postponed,trIndex)"> <i></i>
								</label></td>
								
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="remarksOpr{{trIndex}}"
												name="remarksNoOpr{{trIndex}}"
												data-ng-model="rowOpr.remarksOpr"
												ng-disabled="(rowOpr.status=='A') || rowOpr.rowoprDisabled" />
										</div>
									</div>
								</td>
								
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-center" style="width: 70px;"
												maxlength="200" id="daCodeOpr{{trIndex}}"
												name="daCodeOpr{{trIndex}}"
												data-ng-model="rowOpr.daCodeOpr"
												ng-disabled="true" />
										</div>
									</div>
								</td>

								<!-- <td class="" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'"><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="rowOpr.autoEntryOpr">
										<i></i> </label></td> -->
										
										
									<td class="" ng-if="disbursementAccount.supplierCode == 'VGLO0006' || disbursementAccount.supplierCode == 'VGLO0004'">
									<selectivity list="autoEntryList" 
										property="rowOpr.autoEntryOpr"
										ng-model="rowOpr.autoEntryOpr" 
										
										friendly-name="Port" form-name="disbursementAccountForm"></selectivity>
									</td>
							</tr>
							
							
							<!-- disbursementAccount.indiaPort -->
							<tr ng-show="disbursementAccount.indiaPort" ng-if="rowOpr.tcAmountOpr > 0 && (disbursementAccount.portCode.indexOf('INCOK')<0 && disbursementAccount.portCode.indexOf('INIXY')<0 && disbursementAccount.portCode.indexOf('INTUT')<0 && disbursementAccount.portCode.indexOf('INKRI')<0 && disbursementAccount.portCode.indexOf('ADANI')<0 && disbursementAccount.portCode.indexOf('IMICT')<0 && disbursementAccount.portCode.indexOf('INPAV')<0 && disbursementAccount.portCode.indexOf('INHZA')<0)">

								<td><label class="i-checks m-b-none"></label><label
									class="i-checks"> <input type="checkbox"
										class="checkbox style-0" checked="checked"
										ng-false-value="'N'" ng-true-value="'Y'" name="chkIndTaxOpr"
										id="chkIndTaxOpr" ng-model="rowOpr.chkIndTaxOpr | number:2"
										ng-change="chkIndTaxOpr(rowOpr)"> <i></i></label></td>

								<td colspan="1" ng-if="!isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">Ser.Tax-14% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												id="serviceTaxOpr{{trIndex}}"
												ng-model="rowOpr.serviceTaxOpr | number:2" name="serviceTaxOpr"
												ng-disabled="true"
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
												ng-model="row.krishiKalyanTaxOpr | number:2"
												name="krishiKalyanTaxOpr{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								<td ng-if="isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Is Inter-State </label>
										<div class="col-md-3">
											<label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterState" ng-model="rowOpr.isInterStateOpr | number:2"
												ng-change="chkIndTaxOpr(rowOpr)"
												ng-disabled="rowOpr.status=='A'"> <i></i></label>
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && rowOpr.isInterStateOpr">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.iGSTOpr | number:2" name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && rowOpr.isInterStateOpr"></td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> SGST - 9% </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.sGSTOpr | number:2" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"> CGST - 9% </label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.cGSTOpr | number:2" name="cGSTOpr" ng-disabled="true"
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
					</table> --%>
					
					
					
					
					
					<div class="table-responsive">
					<div>
					<label class="col-md-4 control-label" ng-if="aaa == false"><b>No Details Found</b>
								</label>
					</div>
						<div class="padding-right-5">
						<div>
						
						</div>
							<div class="col-md-4">
							
								<!-- <button ng-click="addRowOp(disbursementAccount.operationtables)"
									class="btn btn-sm btn-info" tooltip="Add Row" type="button">
									<i class="fa fa-plus"></i>
								</button> -->
								<!-- <button 
									ng-click="getOtherCost(disbursementAccount.operationtables)"
									class="btn btn-sm btn-info" tooltip="Add Row" type="button">
									<i>GET DETAILS</i>
								</button> -->
								<!-- <button
									ng-click="removeRowOp(disbursementAccount.operationtables)"
									class="btn btn-sm btn-danger" type="button" tooltip="Delete">
									<i class="fa  fa-trash-o"></i>
								</button> -->
							</div>
							<!-- <div class="col-md-8"
								ng-if="disbursementAccount.companyCode!='C0001'">
								<div class="form-group">
									<label class="col-md-6 control-label">Total </label>
									<div class="col-md-3">
										<input type="text" class="form-control input-sm text-right"
											ng-model="disbursementAccount.totalTCAmountOpr" readonly
											name="TC Total" placeholder="0.0">
									</div>
									<div class="col-md-3">
										<input type="text" class="form-control input-sm text-right"
											ng-model="disbursementAccount.totalBCAmountOpr" readonly
											name="BC Total" placeholder="0.0">
									</div>
								</div>
							</div> -->
						</div>
					</div>



					<!-- <div class="col-md-12">
						<div class="form-group" style="margin-right: 122px;">
							<label class="col-md-7 control-label">Total </label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalActualTCAmountOpr | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 13px;"
									ng-model="disbursementAccount.totalActualBCAmountOpr | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 20px;"
									ng-model="disbursementAccount.totalTCAmountOpr | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 27px;"
									ng-model="disbursementAccount.totalBCAmountOpr | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>
						</div>

					</div> -->

					<div class="col-md-12">
						<div class="form-group" style="margin-right: 122px;">
							<label class="col-md-7 control-label"><B>GRAND TOTAL</B>
							</label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.grandtotalActualTCAmount | number:2"
									readonly name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 13px;"
									ng-model="disbursementAccount.grandtotalActualBCAmount | number:2"
									readonly name="BC Total" placeholder="0.0">
							</div>
							
							<div class="col-md-1" ng-if="agentAgencyGrandTotalFlag">
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 20px;"
									ng-model="agentAgencyGrandTotalFlagTc" readonly
									name="TC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" ng-if="!agentAgencyGrandTotalFlag">
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 20px;"
									ng-model="disbursementAccount.grandtotalTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							
							<div class="col-md-1" ng-if="agentAgencyGrandTotalFlag">
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 27px;"
									ng-model="agentAgencyGrandTotalFlagBc" readonly
									name="BC Total" placeholder="0.0">
							</div>
							
							<div class="col-md-1" ng-if="!agentAgencyGrandTotalFlag">
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 27px;"
									ng-model="disbursementAccount.grandtotalBCAmount | number:2" readonly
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
					<!-- <div class="" ng-repeat="(tIndex, crtable) in disbursementAccount.credittables">
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
            <th colspan=1 class="width_1"></th>
            <th colspan=1 class="width_10 text-center">Port Expences</th>
            <th colspan=1 class="width_10 text-center">Sub Group Acct.</th>
            <th colspan=1 class="width_13 text-center">Account Head</th>
            <th colspan=1 class="width_10 text-center">Invoice No.</th>
            <th colspan=1 class="width_10 text-center">Ref. ID</th>
            <th colspan=1 class=" width_10 text-center">Currency</th>
            <th colspan=1 class=" width_10 text-center">Rate</th>            
            <th colspan=1 class=" width_10 text-center">Amount</th>            
            <th colspan=1 class="width_10 text-center">Amount (USD)</th>
            <th colspan=1 class="width_1"></th>          
          </tr>
        </thead>
        <tbody ng-repeat="(trIndex, row) in crtable.crTblRow" >
         <tr>
             <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
                       
           <td>
              <div class="row">
               <div class="col-xs-12">
             <input type="text" placeholder="Search Account Head" ng-model="row.expenseType" name="expenseType0{{trIndex}}"
                                          typeahead="ac.id as ac.text for ac in portExpList | filter:$viewValue | limitTo:10" 
                                          class="form-control input-sm" required >
              <selectivity  list="portExpList" property="row.expenseType" id="expenseType0{{trIndex}}" object="tempDropDownObj"></selectivity>                              
   
            </div>
           </div>
          </td>
           <td>
              <div class="row">
               <div class="col-xs-12">
                             
                     <input type="text" placeholder="Search Sub Group Account" ng-model="row.subGroupAcct" id="subGroupAcct0{{trIndex}}"
                                          typeahead="ac  as ac.text for ac in subGroupAcctLsit | filter:$viewValue | limitTo:10"  typeahead-on-select='fetchAcctHeadDescription($item, row, $label)'
                                          class="form-control input-sm" required >
                                          
             <selectivity  list="subGroupAcctLsit" property="row.subGroupAcctCode" id="subGroupAcctCode0{{trIndex}}" object="tempDropDownObj"></selectivity>
                                          
            </div>
           </div>
          </td>
          <td>
              <div class="row">
               <div class="col-xs-12">
               <selectivity  list="acctHeadList" property="row.accountHeadCode" id="accountHeadCode0{{trIndex}}" object="tempDropDownObj"></selectivity>
                <input type="text" placeholder="Search Account Head" ng-model="row.accountHeadCode" name="accountHeadCode0{{trIndex}}"
                                          typeahead="ac as ac.text for ac in acctHeadList | filter:$viewValue | limitTo:10"  typeahead-on-select='setAcctHeadCode($item, row, $label)'
                                          class="form-control input-sm" required >               
          
            </div>
           </div>
          </td>
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="invoiceNo0{{trIndex}}" data-ng-model="row.invoiceNo" required />
                 </div>
                </div>
             </td>
             <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="refId0{{trIndex}}" data-ng-model="row.refId" required />
                 </div>
                </div>
             </td>
             <td class="width_10">
              <div class="row" >
               <div class="col-xs-12"> 
                <selectivity  list="currencyList" property="row.currencyCode" id="currencyCode0{{trIndex}}" object="tempDropDownObj"></selectivity>
                  <input type="text" placeholder="Search Currecny" ng-model="row.currencyCode" name="currencyCode0{{trIndex}}"
                                          typeahead="ac.id  as ac.id for ac in currencyList | filter:$viewValue | limitTo:10"  typeahead-on-select='setExchangeRate($item, $model, $label)'
                                          class="form-control input-sm" required >
                 </div>
                </div>
            
             </td>
             <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="exchangeRate0{{trIndex}}" data-ng-model="row.exchangeRate" required />
                 </div>
                </div>
             </td>
             <td>
              <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="localAmount0{{trIndex}}" data-ng-model="row.localAmount" 
                ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" ng-keyup="amountCalculation(row.localAmount,trIndex,row)" required />
                 </div>
                </div>
             </td>
             <td>
              <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="usdAmount0{{trIndex}}" data-ng-model="row.usdAmount" required />
                 </div>
                </div>
             </td>
       </tr>
       </tbody>
      </table>      
      <div class="padding-right-5" >
       <div class="col-xs-4"> 
           <button ng-click="addRow(crtable)" class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" type="button">
            <i class="fa fa-plus"></i>
           </button>
           <button ng-click="removeRow(crtable)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
            <i class="fa  fa-trash-o"></i>
           </button>
           </div>
            <div class="col-xs-5 text-right">
            SUB TOTAL
            </div>
           <div class="col-xs-3"> 
            <div class="col-xs-1"> </div>
            <div class="col-xs-5"> 
            <input type="text" class="form-control input-sm" name="totalLocalAmount" data-ng-model="disbursementAccount.totalLocalAmount" required />
            </div>
            <div class="col-xs-5"> 
             <input type="text" class="form-control input-sm" name="totalUsdAmount" data-ng-model="disbursementAccount.totalUsdAmount" required />
             </div>
             </div>
      </div> /padding-right-5 - /AddOrRmvebtn
 </div>  -->
					<!--      <div class="row">
           <div class="col-md-12">      
                     <div class="col-xs-4"> 
         
         </div>
            <div class="col-xs-5 text-right">
           GRAND TOTAL
            </div>
           <div class="col-xs-3"> 
            <div class="col-xs-1"> </div>
            <div class="col-xs-5"> 
            <input type="text" class="form-control input-sm" name="grandTotalLocalAmount" data-ng-model="disbursementAccount.grandTotalLocalAmount" required />
            </div>
            <div class="col-xs-5"> 
             <input type="text" class="form-control input-sm" name="grandTotalUsdAmount" data-ng-model="disbursementAccount.grandTotalUsdAmount" required />
             </div>
             </div>   
           </div>
         </div> -->
				</div>




				<br>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" id="savebt" ng-model="savebt"
								type="button"
								ng-click="submit(disbursementAccountForm,disbursementAccount)"
								ng-if="isEdit!='true'">
								<i class="fa fa-plus"></i> Save
							</button>

							<button class="btn btn-success" id="final" ng-model="final"
								type="button"
								ng-click="submitFinal(disbursementAccountForm,disbursementAccount)">
								Submit</button>


							<button class="btn btn-info" type="button" ng-if="isEdit!='true'"
								ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-success" id="updatebt" type="button"
								ng-if="isEdit=='true'"
								ng-click="submit(disbursementAccountForm,disbursementAccount)">
								<i class="fa fa-save"></i> Update
							</button>


							<button class="btn btn-danger" type="reset" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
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
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>Service Tax</td>
		<td align="right">{{0}}</td>
		<td align="right">{{0}}</td>
		<td align="right">{{charges.serviceTax}}</td>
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
<script type="text/ng-template" id="fileGenModal">
<div class="modal-header" style="background-color:#F9F9F9;"> <b>MSA Details</b> </div>
<div class="row">
<div class="col-lg-12">
<div class="col-lg-12" style="background-color:#FFFFFF;">
<label class="Control-label"><br>Last Submitted MSA for the Agent is : {{supplierstat.monthYear}}<br><label>
</div>
</div> 
</div>
<div class="modal-footer" style="background-color:#F9F9F9;">
<div style="margin-right:34%">

</div>
</div>
</script>

<script type="text/ng-template" id="porttariff123">
   
   <a href ng-model="tab =  1"  aria-controls="home" ></a>
  <br>
  <div ng-show="tab == 1">
   <div style="overflow: scroll; height: auto; width: 100% ;overflow-x:hidden;overflow-y:hidden">
              <div id="detailsdata" class="handsontable" ></div></div>
        </div>
</script>

<script type="text/ng-template" id="slotCostDtl">

<div class="modal-header bold"> Slot Cost Details </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
<div ng-if="slotCostDtlList.length == 0 || slotCostDtlObj.totalCost==0">

<span style="color:red;" class="bold">Slot cost details not found!. </span>

</div>
   <table border=1 cellspacing=0 cellpadding=0
              bordercolor="#808080"
              class="table table-striped table-hover dataTable no-footer booksfixed">
       <thead class="tr-thead dataTables-Main-Head" ng-if="slotCostDtlList.length > 0 && slotCostDtlObj.totalCost>0">

        <tr>
<th class="width_6">Quotation No.</th>
<th class="width_6">Customer</th>
<th class="width_6">Slot</th>
<th class="width_6" ng-if="slotCostDtlObj.m20>0">M20</th>
<th class="width_6" ng-if="slotCostDtlObj.m40>0">M40</th>
<th class="width_6" ng-if="slotCostDtlObj.m45>0">M45</th>
<th class="width_6" ng-if="slotCostDtlObj.d20>0">D20</th>
<th class="width_6" ng-if="slotCostDtlObj.d40>0">D40</th>
<th class="width_6" ng-if="slotCostDtlObj.d45>0">D45</th>
<th class="width_6" ng-if="slotCostDtlObj.r20>0">R20</th>
<th class="width_6" ng-if="slotCostDtlObj.r40>0">R40</th>
<th class="width_6" ng-if="slotCostDtlObj.oog20>0">OOG20</th>
<th class="width_6" ng-if="slotCostDtlObj.oog40>0">OOG40</th>
<th class="width_6" ng-if="slotCostDtlObj.rI20>0">RI20</th>
<th class="width_6" ng-if="slotCostDtlObj.rI40>0">RI40</th>
<th class="width_6" ng-if="slotCostDtlObj.flexi20>0">FLEXI_20</th>
<th class="width_6" ng-if="slotCostDtlObj.flexi40>0">FLEXI_40</th>
<th class="width_6" ng-if="slotCostDtlObj.im20>0">IMCO_20</th>
<th class="width_6" ng-if="slotCostDtlObj.im40>0">IMCO_40</th>
<th class="width_6" ng-if="slotCostDtlObj.oogSlotLoss>0">OOG Slot Loss</th>

<th class="width_6" ng-if="slotCostDtlObj.m20Rate>0">M20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.m40Rate>0">M40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.m45Rate>0">M45 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d20Rate>0">D20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d40Rate>0">D40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d45Rate>0">D45 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.r20Rate>0">R20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.r40Rate>0">R40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.oog20Rate>0">OOG20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.oog40Rate>0">OOG40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rI20Rate>0">RI20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rI40Rate>0">RI40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rev>0">Cost</th>
<th class="width_6" ng-if="slotCostDtlObj.rebate>0">Rebate</th>
<th class="width_6" ng-if="slotCostDtlObj.totalCost>0">Cost-Rebate</th>
           </tr>
       </thead>
      
       <tbody class="tr-tbody" >
        <tr ng-repeat="slotCostDtl in slotCostDtlList" ng-init="$rowIndex = $index" ng-if="slotCostDtlList.length > 0  &&  slotCostDtl.stack=='VERESK' " style="background-color:#98fb98 !important">
 <td class="width_6 padding-text-align text-left "  >
            <span>{{slotCostDtl.pqNo}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{slotCostDtl.mloName}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{slotCostDtl.slotName}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0 ">
            <span>{{slotCostDtl.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span>{{slotCostDtl.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span>{{slotCostDtl.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span>{{slotCostDtl.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span>{{slotCostDtl.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span>{{slotCostDtl.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span>{{slotCostDtl.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span>{{slotCostDtl.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span>{{slotCostDtl.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span>{{slotCostDtl.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span>{{slotCostDtl.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span>{{slotCostDtl.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span>{{slotCostDtl.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span>{{slotCostDtl.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span>{{slotCostDtl.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span>{{slotCostDtl.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span>{{slotCostDtl.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span>{{slotCostDtl.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span>{{slotCostDtl.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span>{{slotCostDtl.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span>{{slotCostDtl.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span>{{slotCostDtl.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span>{{slotCostDtl.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span>{{slotCostDtl.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span>{{slotCostDtl.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span>{{slotCostDtl.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span>{{slotCostDtl.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span>{{slotCostDtl.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span>{{slotCostDtl.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtl.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtl.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span>{{slotCostDtl.totalCost}}</span>            
         </td>
        </tr>

     <tr ng-repeat="slotCostDtl in slotCostDtlList" ng-init="$rowIndex = $index" ng-if="slotCostDtlList.length > 0  &&  slotCostDtl.stack!='VERESK' " >
 <td class="width_6 padding-text-align text-left "  >
            <span>{{slotCostDtl.pqNo}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{slotCostDtl.mloName}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{slotCostDtl.slotName}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0 ">
            <span>{{slotCostDtl.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span>{{slotCostDtl.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span>{{slotCostDtl.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span>{{slotCostDtl.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span>{{slotCostDtl.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span>{{slotCostDtl.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span>{{slotCostDtl.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span>{{slotCostDtl.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span>{{slotCostDtl.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span>{{slotCostDtl.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span>{{slotCostDtl.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span>{{slotCostDtl.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span>{{slotCostDtl.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span>{{slotCostDtl.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span>{{slotCostDtl.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span>{{slotCostDtl.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span>{{slotCostDtl.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span>{{slotCostDtl.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span>{{slotCostDtl.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span>{{slotCostDtl.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span>{{slotCostDtl.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span>{{slotCostDtl.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span>{{slotCostDtl.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span>{{slotCostDtl.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span>{{slotCostDtl.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span>{{slotCostDtl.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span>{{slotCostDtl.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span>{{slotCostDtl.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span>{{slotCostDtl.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtl.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtl.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span>{{slotCostDtl.totalCost}}</span>            
         </td>
        </tr>
      

<tr ng-if="slotCostDtlList.length > 0 && slotCostDtlObj.totalCost>0">
         <td class="width_6 padding-text-align text-left " colspan="3" >          
            <span class="bold">Total</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0">
            <span class="bold">{{slotCostDtlObj.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span class="bold">{{slotCostDtlObj.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span class="bold">{{slotCostDtlObj.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span class="bold">{{slotCostDtlObj.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span class="bold">{{slotCostDtlObj.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span class="bold">{{slotCostDtlObj.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span class="bold">{{slotCostDtlObj.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span class="bold">{{slotCostDtlObj.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span class="bold">{{slotCostDtlObj.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span class="bold">{{slotCostDtlObj.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span class="bold">{{slotCostDtlObj.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span class="bold">{{slotCostDtlObj.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span class="bold">{{slotCostDtlObj.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span class="bold">{{slotCostDtlObj.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span class="bold">{{slotCostDtlObj.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span class="bold">{{slotCostDtlObj.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span class="bold">{{slotCostDtlObj.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span class="bold">{{slotCostDtlObj.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span class="bold">{{slotCostDtlObj.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span class="bold">{{slotCostDtlObj.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span class="bold">{{slotCostDtlObj.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span class="bold">{{slotCostDtlObj.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span class="bold">{{slotCostDtlObj.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span class="bold">{{slotCostDtlObj.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span class="bold">{{slotCostDtlObj.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span class="bold">{{slotCostDtlObj.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span class="bold">{{slotCostDtlObj.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span class="bold">{{slotCostDtlObj.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span class="bold">{{slotCostDtlObj.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtlObj.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right "  ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtlObj.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span class="bold">{{slotCostDtlObj.totalCost}}</span>            
         </td>
	
        </tr>
       </tbody>
 
    </table>
<br>
 <span style="width: 15px; height: 15px; float: left; background-color:#98fb98 !important"></span><span>
           * VERESK LOADING.</span>
<br>
   </div> 
  </div>
 </div> 
</div>
<div class="modal-footer">

 
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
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
		<td>{{charges.rate | number:2}}</td>
		<td>{{charges.amount | number:2}}</td>
		<td>{{charges.gst | number:2}}</td>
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
  <script type="text/ng-template" id="THC">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend class="text-center"> Terminal Handling Charges </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>
        <th></th>
        <th class="text-center" colspan="4">Regular</th>
        <th class="text-center" colspan="4">Transhipment
</th>
		<th></th>
       </tr>		
<tr>
        <th></th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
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
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Amount</th>

       </tr>
      </thead>
      <tbody class="dataTables-Main-Body"  >
<tr>
        <td align="center">M20 </td>
		<td align="right">{{THCList.import_m20}}</td>
		<td align="right">{{THCList.lcm20}}</td>	

		<td align="right">{{THCList.export_m20}}</td>
		<td align="right">{{THCList.lcm20}}</td>	
	   
        <td align="right">{{Transhipment.import_m20}}</td>
		<td align="right">{{Transhipment.lcm20}}</td>	

		<td align="right">{{Transhipment.export_m20}}</td>
		<td align="right">{{Transhipment.lcm20}}</td>	
	
		<td align="right">{{THCList.m20_rate}}</td>

       </tr>
<tr >
        <td align="center">M40</td>
		<td align="right">{{THCList.import_m40}}</td>
		<td align="right">{{THCList.lcm40}}</td>	

		<td align="right">{{THCList.export_m40}}</td>
		<td align="right">{{THCList.lcm40}}</td>	
	   
        <td align="right">{{Transhipment.import_m40}}</td>
		<td align="right">{{Transhipment.lcm40}}</td>	

		<td align="right">{{Transhipment.export_m40}}</td>
		<td align="right">{{Transhipment.lcm40}}</td>	

		<td align="right">{{THCList.m40_rate}}</td>

       </tr>
<tr >
        <td align="center">M45</td>
				<td align="right">{{THCList.import_m45}}</td>
		<td align="right">{{THCList.lcm45}}</td>	

		<td align="right">{{THCList.export_m45}}</td>
		<td align="right">{{THCList.lcm45}}</td>	
	   
        <td align="right">{{Transhipment.import_m45}}</td>
		<td align="right">{{Transhipment.lcm45}}</td>	

		<td align="right">{{Transhipment.export_m45}}</td>
		<td align="right">{{Transhipment.lcm45}}</td>	

		<td align="right">{{THCList.m45_rate}}</td>

       </tr>
 <tr >
        <td align="center">D20</td>
		<td align="right">{{THCList.import_d20}}</td>
		<td align="right">{{THCList.lcd20}}</td>	

		<td align="right">{{THCList.export_d20}}</td>
		<td align="right">{{THCList.lcd20}}</td>	
	   
        <td align="right">{{Transhipment.import_d20}}</td>
		<td align="right">{{Transhipment.lcd20}}</td>	

		<td align="right">{{Transhipment.export_d20}}</td>
		<td align="right">{{Transhipment.lcd20}}</td>	 

		<td align="right">{{THCList.d20_rate}}</td>

       </tr>
 <tr >
        <td align="center">D40</td>
		<td align="right">{{THCList.import_d40}}</td>
		<td align="right">{{THCList.lcd40}}</td>	

		<td align="right">{{THCList.export_d40}}</td>
		<td align="right">{{THCList.lcd40}}</td>	
	   
        <td align="right">{{Transhipment.import_d40}}</td>
		<td align="right">{{Transhipment.lcd40}}</td>	

		<td align="right">{{Transhipment.export_d40}}</td>
		<td align="right">{{Transhipment.lcd40}}</td>	 

		<td align="right">{{THCList.d40_rate}}</td>

       </tr>
<tr >
        <td align="center">D45</td>
		<td align="right">{{THCList.import_d45}}</td>
		<td align="right">{{THCList.lcd45}}</td>	

		<td align="right">{{THCList.export_d45}}</td>
		<td align="right">{{THCList.lcd45}}</td>	
	   
        <td align="right">{{Transhipment.import_d45}}</td>
		<td align="right">{{Transhipment.lcd45}}</td>	

		<td align="right">{{Transhipment.export_d45}}</td>
		<td align="right">{{Transhipment.lcd45}}</td>	

		<td align="right">{{THCList.d45_rate}}</td>

       </tr>
<tr>
        <td align="center">R20</td>
		<td align="right">{{THCList.import_r20}}</td>
		<td align="right">{{THCList.lcr20}}</td>	

		<td align="right">{{THCList.export_r20}}</td>
		<td align="right">{{THCList.lcr20}}</td>	
	   
        <td align="right">{{Transhipment.import_r20}}</td>
		<td align="right">{{Transhipment.lcr20}}</td>	

		<td align="right">{{Transhipment.export_r20}}</td>
		<td align="right">{{Transhipment.lcr20}}</td>

		<td align="right">{{THCList.r20_rate}}</td>

       </tr>
<tr >
        <td align="center">R40</td>
		<td align="right">{{THCList.import_r40}}</td>
		<td align="right">{{THCList.lcr40}}</td>	

		<td align="right">{{THCList.export_r40}}</td>
		<td align="right">{{THCList.lcr40}}</td>	
	   
        <td align="right">{{Transhipment.import_r40}}</td>
		<td align="right">{{Transhipment.lcr40}}</td>	

		<td align="right">{{Transhipment.export_r40}}</td>
		<td align="right">{{Transhipment.lcr40}}</td>

		<td align="right">{{THCList.r40_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG20</td>
		<td align="right">{{THCList.import_oog20}}</td>
		<td align="right">{{THCList.lcoog20}}</td>	

		<td align="right">{{THCList.export_oog20}}</td>
		<td align="right">{{THCList.lcoog20}}</td>	
	   
        <td align="right">{{Transhipment.import_oog20}}</td>
		<td align="right">{{Transhipment.lcoog20}}</td>	

		<td align="right">{{Transhipment.export_oog20}}</td>
		<td align="right">{{Transhipment.lcoog20}}</td>

		<td align="right">{{THCList.oog20_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG40</td>
		<td align="right">{{THCList.import_oog40}}</td>
		<td align="right">{{THCList.lcoog40}}</td>	

		<td align="right">{{THCList.export_oog40}}</td>
		<td align="right">{{THCList.lcoog40}}</td>	
	   
        <td align="right">{{Transhipment.import_oog40}}</td>
		<td align="right">{{Transhipment.lcoog40}}</td>	

		<td align="right">{{Transhipment.export_oog40}}</td>
		<td align="right">{{Transhipment.lcoog40}}</td>

		<td align="right">{{THCList.oog40_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 20</td>
		<td align="right">{{THCList.import_imco20}}</td>
		<td align="right">{{THCList.lcimco20}}</td>	

		<td align="right">{{THCList.export_imco20}}</td>
		<td align="right">{{THCList.lcimco20}}</td>	
	   
        <td align="right">{{Transhipment.import_imco20}}</td>
		<td align="right">{{Transhipment.lcimco20}}</td>	

		<td align="right">{{Transhipment.export_imco20}}</td>
		<td align="right">{{Transhipment.lcimco20}}</td>

		<td align="right">{{THCList.im20_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 40</td>
		<td align="right">{{THCList.import_imco40}}</td>
		<td align="right">{{THCList.lcimco40}}</td>	

		<td align="right">{{THCList.export_imco40}}</td>
		<td align="right">{{THCList.lcimco40}}</td>	
	   
        <td align="right">{{Transhipment.import_imco40}}</td>
		<td align="right">{{Transhipment.lcimco40}}</td>	

		<td align="right">{{Transhipment.export_imco40}}</td>
		<td align="right">{{Transhipment.lcimco40}}</td>

		<td align="right">{{THCList.im40_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 20</td>
		<td align="right">{{THCList.import_flexi20}}</td>
		<td align="right">{{THCList.lcflexi20}}</td>	

		<td align="right">{{THCList.export_flexi20}}</td>
		<td align="right">{{THCList.lcflexi20}}</td>	
	   
        <td align="right">{{Transhipment.import_flexi20}}</td>
		<td align="right">{{Transhipment.lcflexi20}}</td>	

		<td align="right">{{Transhipment.export_flexi20}}</td>
		<td align="right">{{Transhipment.lcflexi20}}</td>

		<td align="right">{{THCList.flexi20_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 40</td>
		<td align="right">{{THCList.import_flexi40}}</td>
		<td align="right">{{THCList.lcflexi40}}</td>	

		<td align="right">{{THCList.export_flexi40}}</td>
		<td align="right">{{THCList.lcflexi40}}</td>	
	   
        <td align="right">{{Transhipment.import_flexi40}}</td>
		<td align="right">{{Transhipment.lcflexi40}}</td>	

		<td align="right">{{Transhipment.export_flexi40}}</td>
		<td align="right">{{Transhipment.lcflexi40}}</td>

		<td align="right">{{THCList.flexi40_rate}}</td>

       </tr>
 <tr >
        <td align="center">DI20</td>
		<td align="right">{{THCList.import_di20}}</td>
		<td align="right">{{THCList.lcdi20}}</td>	

		<td align="right">{{THCList.export_di20}}</td>
		<td align="right">{{THCList.lcdi20}}</td>	
	   
        <td align="right">{{Transhipment.import_di20}}</td>
		<td align="right">{{Transhipment.lcdi20}}</td>	

		<td align="right">{{Transhipment.export_di20}}</td>
		<td align="right">{{Transhipment.lcdi20}}</td>

		<td align="right">{{THCList.di20_rate}}</td>

       </tr>
<tr >
        <td align="center">DI40</td>
		<td align="right">{{THCList.import_di40}}</td>
		<td align="right">{{THCList.lcdi40}}</td>	

		<td align="right">{{THCList.export_di40}}</td>
		<td align="right">{{THCList.lcdi40}}</td>	
	   
        <td align="right">{{Transhipment.import_di40}}</td>
		<td align="right">{{Transhipment.lcdi40}}</td>	

		<td align="right">{{Transhipment.export_di40}}</td>
		<td align="right">{{Transhipment.lcdi40}}</td>

		<td align="right">{{THCList.di40_rate}}</td>

       </tr>
<tr >
        <td align="center">General Mertic</td>
		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	

		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	
	   
        <td align="right">{{Transhipment.general_mertic}}</td>
		<td align="right">{{Transhipment.general_mertic}}</td>	

		<td align="right">{{Transhipment.general_mertic}}</td>
		<td align="right">{{Transhipment.general_mertic}}</td>

		<td align="right">{{THCList.general_mertic}}</td>

       </tr><tr >
        <td align="center">stevedore</td>
		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	
	   
        <td align="right">{{Transhipment.stevedore}}</td>
		<td align="right">{{Transhipment.stevedore}}</td>	

		<td align="right">{{Transhipment.stevedore}}</td>
		<td align="right">{{Transhipment.stevedore}}</td>

		<td align="right">{{THCList.stevedore}}</td>

       </tr>
<tr >
        <td align="center">MUNTAJAT CARGO</td>
		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	

		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	
	   
        <td align="right">{{Transhipment.muntajat}}</td>
		<td align="right">{{Transhipment.muntajat}}</td>	

		<td align="right">{{Transhipment.muntajat}}</td>
		<td align="right">{{Transhipment.muntajat}}</td>

		<td align="right">{{THCList.muntajat}}</td>

       </tr>

      </tbody>
     </table>   
    </div>
	
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="total  | number:2"  disabled>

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
  
<script type="text/ng-template" id="THCOther">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend class="text-center"> Terminal Handling Charges </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>
        <th align="text-center">Tariff Currency : {{THCList.currency}}</th>
        <th class="text-center" colspan="4">Regular</th>
</th>
		<th></th>
       </tr>		
<tr>
        <th align="center">Exchange Rate : {{THCList.exchangerate}}</th>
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
      <tbody class="dataTables-Main-Body"  >
<tr>
        <td align="center">M20 </td>
		<td align="right">{{THCList.import_m20}}</td>
		<td align="right">{{THCList.m20l}}</td>	

		<td align="right">{{THCList.export_m20}}</td>
		<td align="right">{{THCList.m20d}}</td>	
	
		<td align="right">{{THCList.m20_rate}}</td>

       </tr>
<tr >
        <td align="center">M40</td>
		<td align="right">{{THCList.import_m40}}</td>
		<td align="right">{{THCList.m40l}}</td>	

		<td align="right">{{THCList.export_m40}}</td>
		<td align="right">{{THCList.m40d}}</td>	
	  
		<td align="right">{{THCList.m40_rate}}</td>

       </tr>
<tr >
        <td align="center">M45</td>
				<td align="right">{{THCList.import_m45}}</td>
		<td align="right">{{THCList.m45l}}</td>	

		<td align="right">{{THCList.export_m45}}</td>
		<td align="right">{{THCList.m45d}}</td>	
	
		<td align="right">{{THCList.m45_rate}}</td>

       </tr>
 <tr >
        <td align="center">D20</td>
		<td align="right">{{THCList.import_d20}}</td>
		<td align="right">{{THCList.d20l}}</td>	

		<td align="right">{{THCList.export_d20}}</td>
		<td align="right">{{THCList.d20d}}</td>	
	   
		<td align="right">{{THCList.d20_rate}}</td>

       </tr>
 <tr >
        <td align="center">D40</td>
		<td align="right">{{THCList.import_d40}}</td>
		<td align="right">{{THCList.d40l}}</td>	

		<td align="right">{{THCList.export_d40}}</td>
		<td align="right">{{THCList.d40d}}</td>	
	  
		<td align="right">{{THCList.d40_rate}}</td>

       </tr>
<tr >
        <td align="center">D45</td>
		<td align="right">{{THCList.import_d45}}</td>
		<td align="right">{{THCList.d45l}}</td>	

		<td align="right">{{THCList.export_d45}}</td>
		<td align="right">{{THCList.d45d}}</td>	
	
		<td align="right">{{THCList.d45_rate}}</td>

       </tr>
<tr>
        <td align="center">R20</td>
		<td align="right">{{THCList.import_r20}}</td>
		<td align="right">{{THCList.r20l}}</td>	

		<td align="right">{{THCList.export_r20}}</td>
		<td align="right">{{THCList.r20d}}</td>	

		<td align="right">{{THCList.r20_rate}}</td>

       </tr>
<tr >
        <td align="center">R40</td>
		<td align="right">{{THCList.import_r40}}</td>
		<td align="right">{{THCList.r40l}}</td>	

		<td align="right">{{THCList.export_r40}}</td>
		<td align="right">{{THCList.r40d}}</td>	
	   
		<td align="right">{{THCList.r40_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG20</td>
		<td align="right">{{THCList.import_oog20}}</td>
		<td align="right">{{THCList.oog20l}}</td>	

		<td align="right">{{THCList.export_oog20}}</td>
		<td align="right">{{THCList.oog20d}}</td>	
	   

		<td align="right">{{THCList.oog20_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG40</td>
		<td align="right">{{THCList.import_oog40}}</td>
		<td align="right">{{THCList.oog40l}}</td>	

		<td align="right">{{THCList.export_oog40}}</td>
		<td align="right">{{THCList.oog40d}}</td>	
	   

		<td align="right">{{THCList.oog40_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 20</td>
		<td align="right">{{THCList.import_imco20}}</td>
		<td align="right">{{THCList.imco20l}}</td>	

		<td align="right">{{THCList.export_imco20}}</td>
		<td align="right">{{THCList.imco20d}}</td>	
	   

		<td align="right">{{THCList.im20_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 40</td>
		<td align="right">{{THCList.import_imco40}}</td>
		<td align="right">{{THCList.imco40l}}</td>	

		<td align="right">{{THCList.export_imco40}}</td>
		<td align="right">{{THCList.imco40d}}</td>	
	   

		<td align="right">{{THCList.im40_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 20</td>
		<td align="right">{{THCList.import_flexi20}}</td>
		<td align="right">{{THCList.flexi20l}}</td>	

		<td align="right">{{THCList.export_flexi20}}</td>
		<td align="right">{{THCList.flexi20d}}</td>	
	   

		<td align="right">{{THCList.flexi20_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 40</td>
		<td align="right">{{THCList.import_flexi40}}</td>
		<td align="right">{{THCList.flexi40l}}</td>	

		<td align="right">{{THCList.export_flexi40}}</td>
		<td align="right">{{THCList.flexi40d}}</td>	
	   

		<td align="right">{{THCList.flexi40_rate}}</td>

       </tr>
 <tr >
        <td align="center">DI20</td>
		<td align="right">{{THCList.import_di20}}</td>
		<td align="right">{{THCList.di20l}}</td>	

		<td align="right">{{THCList.export_di20}}</td>
		<td align="right">{{THCList.di20d}}</td>	
	   

		<td align="right">{{THCList.di20_rate}}</td>

       </tr>
<tr >
        <td align="center">DI40</td>
		<td align="right">{{THCList.import_di40}}</td>
		<td align="right">{{THCList.di40l}}</td>	

		<td align="right">{{THCList.export_di40}}</td>
		<td align="right">{{THCList.di40d}}</td>	
	   

		<td align="right">{{THCList.di40_rate}}</td>

       </tr>
<tr >
        <td align="center">General Mertic</td>
		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	

		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	
	   
		<td align="right">{{THCList.general_mertic}}</td>

       </tr><tr >
        <td align="center">stevedore</td>
		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>

       </tr>
<tr >
        <td align="center">MUNTAJAT CARGO</td>
		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	

		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	
	   

		<td align="right">{{THCList.muntajat}}</td>

       </tr>
<tr >
        <td align="center">ADMINISTRATION AND STAMP DUTY</td>
		<td align="right">{{0}}</td>
		<td align="right">{{THCList.administrationAndStampDuty}}</td>	

		<td align="right">{{0}}</td>
		<td align="right">{{THCList.administrationAndStampDuty}}</td>	
	   

		<td align="right">{{THCList.administrationAndStampDuty}}</td>

       </tr>

      </tbody>
     </table>   
    </div>
	
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="total  | number:2"  disabled>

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
  <script type="text/ng-template" id="THCOtherTerminal">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend class="text-center"> Terminal Handling Charges </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>
        <th></th>
        <th class="text-center" colspan="4">Regular</th>
</th>
		<th></th>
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
      <tbody class="dataTables-Main-Body"  >
<tr>
        <td align="center">M20 </td>
		<td align="right">{{THCList.import_m20}}</td>
		<td align="right">{{THCList.lcm20}}</td>	

		<td align="right">{{THCList.export_m20}}</td>
		<td align="right">{{THCList.lcm20}}</td>	
	
		<td align="right">{{THCList.m20_rate}}</td>

       </tr>
<tr >
        <td align="center">M40</td>
		<td align="right">{{THCList.import_m40}}</td>
		<td align="right">{{THCList.lcm40}}</td>	

		<td align="right">{{THCList.export_m40}}</td>
		<td align="right">{{THCList.lcm40}}</td>	
	  
		<td align="right">{{THCList.m40_rate}}</td>

       </tr>
<tr >
        <td align="center">M45</td>
				<td align="right">{{THCList.import_m45}}</td>
		<td align="right">{{THCList.lcm45}}</td>	

		<td align="right">{{THCList.export_m45}}</td>
		<td align="right">{{THCList.lcm45}}</td>	
	
		<td align="right">{{THCList.m45_rate}}</td>

       </tr>
 <tr >
        <td align="center">D20</td>
		<td align="right">{{THCList.import_d20}}</td>
		<td align="right">{{THCList.lcd20}}</td>	

		<td align="right">{{THCList.export_d20}}</td>
		<td align="right">{{THCList.lcd20}}</td>	
	   
		<td align="right">{{THCList.d20_rate}}</td>

       </tr>
 <tr >
        <td align="center">D40</td>
		<td align="right">{{THCList.import_d40}}</td>
		<td align="right">{{THCList.lcd40}}</td>	

		<td align="right">{{THCList.export_d40}}</td>
		<td align="right">{{THCList.lcd40}}</td>	
	  
		<td align="right">{{THCList.d40_rate}}</td>

       </tr>
<tr >
        <td align="center">D45</td>
		<td align="right">{{THCList.import_d45}}</td>
		<td align="right">{{THCList.lcd45}}</td>	

		<td align="right">{{THCList.export_d45}}</td>
		<td align="right">{{THCList.lcd45}}</td>	
	
		<td align="right">{{THCList.d45_rate}}</td>

       </tr>
<tr>
        <td align="center">R20</td>
		<td align="right">{{THCList.import_r20}}</td>
		<td align="right">{{THCList.lcr20}}</td>	

		<td align="right">{{THCList.export_r20}}</td>
		<td align="right">{{THCList.lcr20}}</td>	

		<td align="right">{{THCList.r20_rate}}</td>

       </tr>
<tr >
        <td align="center">R40</td>
		<td align="right">{{THCList.import_r40}}</td>
		<td align="right">{{THCList.lcr40}}</td>	

		<td align="right">{{THCList.export_r40}}</td>
		<td align="right">{{THCList.lcr40}}</td>	
	   
		<td align="right">{{THCList.r40_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG20</td>
		<td align="right">{{THCList.import_oog20}}</td>
		<td align="right">{{THCList.lcoog20}}</td>	

		<td align="right">{{THCList.export_oog20}}</td>
		<td align="right">{{THCList.lcoog20}}</td>	
	   

		<td align="right">{{THCList.oog20_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG40</td>
		<td align="right">{{THCList.import_oog40}}</td>
		<td align="right">{{THCList.lcoog40}}</td>	

		<td align="right">{{THCList.export_oog40}}</td>
		<td align="right">{{THCList.lcoog40}}</td>	
	   

		<td align="right">{{THCList.oog40_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 20</td>
		<td align="right">{{THCList.import_imco20}}</td>
		<td align="right">{{THCList.lcimco20}}</td>	

		<td align="right">{{THCList.export_imco20}}</td>
		<td align="right">{{THCList.lcimco20}}</td>	
	   

		<td align="right">{{THCList.im20_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 40</td>
		<td align="right">{{THCList.import_imco40}}</td>
		<td align="right">{{THCList.lcimco40}}</td>	

		<td align="right">{{THCList.export_imco40}}</td>
		<td align="right">{{THCList.lcimco40}}</td>	
	   

		<td align="right">{{THCList.im40_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 20</td>
		<td align="right">{{THCList.import_flexi20}}</td>
		<td align="right">{{THCList.lcflexi20}}</td>	

		<td align="right">{{THCList.export_flexi20}}</td>
		<td align="right">{{THCList.lcflexi20}}</td>	
	   

		<td align="right">{{THCList.flexi20_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 40</td>
		<td align="right">{{THCList.import_flexi40}}</td>
		<td align="right">{{THCList.lcflexi40}}</td>	

		<td align="right">{{THCList.export_flexi40}}</td>
		<td align="right">{{THCList.lcflexi40}}</td>	
	   

		<td align="right">{{THCList.flexi40_rate}}</td>

       </tr>
 <tr >
        <td align="center">DI20</td>
		<td align="right">{{THCList.import_di20}}</td>
		<td align="right">{{THCList.lcdi20}}</td>	

		<td align="right">{{THCList.export_di20}}</td>
		<td align="right">{{THCList.lcdi20}}</td>	
	   

		<td align="right">{{THCList.di20_rate}}</td>

       </tr>
<tr >
        <td align="center">DI40</td>
		<td align="right">{{THCList.import_di40}}</td>
		<td align="right">{{THCList.lcdi40}}</td>	

		<td align="right">{{THCList.export_di40}}</td>
		<td align="right">{{THCList.lcdi40}}</td>	
	   

		<td align="right">{{THCList.di40_rate}}</td>

       </tr>
<tr >
        <td align="center">General Mertic</td>
		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	

		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	
	   
		<td align="right">{{THCList.general_mertic}}</td>

       </tr><tr >
        <td align="center">stevedore</td>
		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>

       </tr>
<tr >
        <td align="center">MUNTAJAT CARGO</td>
		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	

		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	
	   

		<td align="right">{{THCList.muntajat}}</td>

       </tr>
<tr >
        <td align="center">ADMINISTRATION AND STAMP DUTY</td>
		<td align="right">{{0}}</td>
		<td align="right">{{THCList.administrationAndStampDuty}}</td>	

		<td align="right">{{0}}</td>
		<td align="right">{{THCList.administrationAndStampDuty}}</td>	
	   

		<td align="right">{{THCList.administrationAndStampDuty}}</td>

       </tr>

      </tbody>
     </table>   
    </div>
	
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="total  | number:2"  disabled>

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
  <script type="text/ng-template" id="portCost">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Port Cost Details </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>Container No</th>
        <th>Container Type</th>
        <th>Load/Discharge</th>
		<th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>{{charges.containerNo}}</td>
		<td>{{charges.containerType}}</td>
		<td>{{charges.load_Discharge}}</td>
		<td>{{charges.estBcAmountTotal}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" class="form-control input-sm" ng-model="estTotal" disabled>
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
  
  <script type="text/ng-template" id="debitNote"> 


<div class="wrapper-md">
  <div class="panel-body padding-0">
<div class="row">
<div class="col-lg-9">
<div class="col-lg-9" style="background-color:#FFFFFF;"> 
<div class="modal-header"> <b>Debit Note No : {{DebitNoteMasterData.debitNoteNo}}</b> </div>
<br>
 <form name="DebitNoteForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
<!-- 					<div class="col-sm-12">
 -->					<div class="col-sm-12 col-md-12 col-lg-12">
					<fieldset ng-disabled="viewDisable">
						<div class="col-lg-4 col-sm-4 col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label bold">Debit Note Date</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="cn_date">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy"
											ng-model="DebitNoteMasterData.debitNoteDate" name="Date"
											id="debitNoteDate" ng-disabled="true"> 
										</span>
									</div>									
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label bold">Payer</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" id="acctHeadName" name="acctHeadName"  ng-model="DebitNoteMasterData.acctHeadName" ng-disabled="true" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label bold">Invoice Number</label>
								<div class="col-md-7 ">
									<input type="text" class="form-control input-sm"
										id="acctHeadName" name="acctHeadName"
										ng-model="DebitNoteMasterData.invoiceNo"  ng-disabled="true" />	
								</div>
							</div>

						</div>
						<div class="col-lg-4 col-sm-4 col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label bold">Invoice Date</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										id="invoiceDate" name="invoiceDate" ng-model="DebitNoteMasterData.invoiceDate"  ng-disabled="true" />
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label bold">Currency</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										id="currencyCode" name="currencyCode"
										ng-model="DebitNoteMasterData.currencyCode"  ng-disabled="true" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label bold">Exchange Rate</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										id="exchangeRate" name="exchangeRate"
										ng-model="DebitNoteMasterData.exchangeRate"  ng-disabled="true"/>
								</div>
							</div>

						</div>
						<div class="col-lg-4 col-sm-4 col-md-4">
<div class="form-group">
								<label class="col-md-5 control-label bold">Debit Note Number</label> 
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										id="companyName" name="companyName"
										data-ng-model="DebitNoteMasterData.debitNoteNo"  ng-disabled="true"/>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label bold">Company</label> 
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										id="companyName" name="companyName"
										data-ng-model="DebitNoteMasterData.companyName"  ng-disabled="true"/>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label bold">Narration</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" id="narration"
										name="narration" data-ng-model="DebitNoteMasterData.narration" ng-disabled="true"  />
								</div>
							</div>
						</div>
						</fieldset>
					</div>
				</div>
				<div class="table-responsive">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_13 text-center">Account Head</th>
								<th colspan=1 class="width_13 text-center">Sub Account</th>
								<!-- <th colspan=1 class="width_10 text-center">Description</th> -->
								<th colspan=1 class="width_10 text-center">Narration</th>
								<th colspan=1 class="width_10 text-center">TC Amt({{DebitNoteMasterData.currencyCode}})</th>
								<th colspan=1 class=" width_10 text-center">BC Amt({{DebitNoteMasterData.companyCurrency}})</th>
								
								<th colspan=1 class="width_1"></th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in DebitNoteMasterData.debittables"  ng-controller="tableViewCtrl">
							<tr>
								<td>
							
									<div class="row">
										<div class="col-xs-12">
										   <input type="text" class="form-control input-sm"  id="AcctCode{{$index}}" name="AcctCode{{$index}}"
										ng-model="row.accountHeadName" ng-disabled="true"/>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
										
											<input type="text" class="form-control input-sm"  id="subAcctCode{{$index}}" name="AcctCode{{$index}}"
											ng-model="row.subAcctName" ng-disabled="true"/>
										</div>
									</div>
								</td>											
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												name="narration" data-ng-model="row.dtlNarration" ng-disabled="true" />
										</div>
									</div>
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm" ng-disabled="true"
												name="tcAmount" data-ng-model="row.tcAmount" />
										</div>
									</div>
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												name="bcAmount" data-ng-model="row.bcAmount"											
												ng-disabled="true" />
										</div>
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="12">
									<div class="col-sm-12">
									<fieldset ng-disabled="viewDisable">
										<!-- Attributes list -->
										<!-- <div class="col-sm-3" >
							        	<label class="col-md-5 control-label"> Attriutes </label>
							        	</div> -->
										<div class="col-sm-2 padding-top-5" ng-if="row.isVoyage">
											<label class="col-md-5 control-label bold"> Voyage </label>
											<div class="col-md-7">
												<!-- <select class="form-control input-sm"
													id="voyageCode{{trIndex}}" ng-model="row.voyageCode"
													ng-options="voy.id as voy.text for voy in voyageList">
												</select> -->
												<!-- <input type="text" class="form-control input-sm"  id="voyageCode{{trIndex}}" name="voyageCode{{trIndex}}"
												ng-model="row.voyageCode" ng-disabled="true"/> -->
												<label class="form-label-control" ng-bind="row.voyageCode"></label>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" ng-if="row.isVessel">
											<label class="col-md-5 control-label bold"> Vessel </label>
											<div class="col-md-7">
												<!-- <select class="form-control input-sm"
													id="vesselCode{{trIndex}}" ng-model="row.vesselCode"
													ng-options="ves.id as ves.text for ves in vesselList">
												</select> -->
												<label class="form-label-control" ng-bind="row.vesselName"></label>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" ng-if="row.isService">
											<label class="col-md-5 control-label bold"> Service </label>
											<div class="col-md-7">
												<!-- <select class="form-control input-sm"
													id="sectorCode{{trIndex}}" ng-model="row.sectorCode"
													ng-options="sec.id as sec.text for sec in sectorList">
												</select> -->
												<label class="form-label-control" ng-bind="row.sectorName"></label>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" ng-if="row.isEmployee">
											<label class="col-md-5 control-label"> Employee </label>
											<div class="col-md-7">
												<select class="form-control input-sm"
													id="employeeCode{{trIndex}}" ng-model="row.employeeCode"
													ng-options="emp.id as emp.text for emp in employeeList">
												</select>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" ng-if="row.isPort">
											<label class="col-md-5 control-label"> Port </label>
											<div class="col-md-7">
												<select class="form-control input-sm"
													id="portCode{{trIndex}}" ng-model="row.portCode"
													ng-options="port.id as port.text for port in portList">
												</select>
											</div>
										</div>

										<div class="col-sm-2 padding-top-5" ng-if="row.isPortSequence">
											<label class="col-md-5 control-label"> Port.Seq </label>
											<div class="col-md-7">
												<input type="text" class="form-control input-sm"
													id="PortSequence{{trIndex}}" ng-model="row.portSequence"
													name="PortSequence" />
											</div>
										</div>

										<div class="col-sm-2 padding-top-5" ng-if="row.isDepartment">
											<label class="col-md-5 control-label"> Department </label>
											<div class="col-md-7">
												<select class="form-control input-sm"
													id="departmentCode{{trIndex}}"
													ng-model="row.departmentCode"
													ng-options="dep.id as dep.text for dep in departmentList">
												</select>
											</div>
										</div>

										<div class="col-sm-2 padding-top-5" ng-if="row.isAgent">
											<label class="col-md-5 control-label"> Agent </label>
											<div class="col-md-7">
												<select class="form-control input-sm"
													id="agentCode{{trIndex}}" ng-model="row.agentCode"
													ng-options="agent.id as agent.text for agent in agentList">
												</select>
											</div>
										</div>

										<div class="col-sm-2 padding-top-5" ng-if="row.isLocation">
											<label class="col-md-5 control-label"> Location </label>
											<div class="col-md-7">
												<select class="form-control input-sm"
													id="countryCode{{trIndex}}" ng-model="row.countryCode"
													ng-options="country.id as country.text for country in countryList">
												</select>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" ng-if="row.isCustomer">
											<label class="col-md-5 control-label"> Customer </label>
											<div class="col-md-7">
												<select class="form-control input-sm"
													id="customerCode{{trIndex}}" ng-model="row.customerCode"
													ng-options="cus.id as cus.text for cus in customerList">
												</select>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" ng-if="row.isSupplier">
											<label class="col-md-5 control-label"> Supplier </label>
											<div class="col-md-7">
												<select class="form-control input-sm"
													id="supplierCode{{trIndex}}" ng-model="row.supplierCode"
													ng-options="sup.id as sup.text for sup in supplierList">
												</select>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" ng-if="row.isDesignation">
											<label class="col-md-5 control-label"> Designation </label>
											<div class="col-md-7">
												<select class="form-control input-sm"
													id="designationCode{{trIndex}}"
													ng-model="row.designationCode"
													ng-options="desig.id as desig.text for desig in designationList">
												</select>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" ng-if="row.isCostCenter">
											<label class="col-md-5 control-label"> CostCtr </label>
											<div class="col-md-7">
												<input type="text" class="form-control input-sm"
													id="CostCenter{{trIndex}}" ng-model="row.costCenter"
													name="CostCenter" />
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" ng-if="row.isCompany">
											<label class="col-md-5 control-label"> Company </label>
											<div class="col-md-7">
												<select class="form-control input-sm"
													id="companyCode{{trIndex}}" ng-model="row.companyCode"
													ng-options="company.id as company.text for company in companyList">
												</select>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" ng-if="row.isQuantityGO">
											<label class="col-md-5 control-label">Qty(MT)GO</label>
											<div class="col-md-7">
												<input type="text" class="form-control input-sm"
													id="QuantityGO{{trIndex}}" ng-model="row.quantityGO"
													name="QuantityGO" />
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" ng-if="row.isQuantityFO">
											<label class="col-md-5 control-label">Qty(MT)FO</label>
											<div class="col-md-7">
												<input type="text" class="form-control input-sm"
													id="QuantityFO{{trIndex}}" ng-model="row.quantityFO"
													name="QuantityFO" />
											</div>
										</div>
										</fieldset>
									</div>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
				<!-- /table-responsive -->

				<div class="row">
					<div class="col-sm-12">
						<div class="form-group pull-right">
							
							<label class="col-md-3 control-label">Total TC Amt({{DebitNoteMasterData.currencyCode}})</label>
							<div class="col-md-3">
								<input type="text" class="form-control input-sm"
									name="totalTCAmount"
									data-ng-model="debitnoteDtlTotalAmt.totalTCAmount"
									ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" disabled />
							</div>
							
							<label class="col-md-3 control-label">Total BC Amt({{DebitNoteMasterData.companyCurrency}})</label>
							<div class="col-md-3">
								<input type="text" class="form-control input-sm"
									name="totalBCAmount"
									data-ng-model="debitnoteDtlTotalAmt.totalBCAmount"
									ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" disabled />
							</div>
							
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
									<button class="btn btn-danger"  ng-if="debitNoteTable==true" ng-click="cancel1()"
											type="button">
											<i class="fa fa-close"></i> Back
										</button>
										<button class="btn btn-danger"  ng-if="debitNoteTable==false" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i>  Back
										</button>
         
										
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
</div>
</div>
</div>
</div>
</div>
</div>
</script>

<script type="text/ng-template" id="allocatedchargesInfo">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Charges Info </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>Voucher No</th>
        <th>Naration</th>
        <th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in allocatedchargesList">
        <td>{{charges.invoiceNo}}</td>
		<td>{{charges.remarks}}</td>
		<td>{{charges.estBcAmountTotal | number:2}}</td>
       </tr>
      </tbody>
     </table>   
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
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total | number:2"  disabled>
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
 
 <script type="text/ng-template" id="daPendingPopUp"> 

<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-heading font-bold">CONFIRMATION</div>
  <div class="panel-body">
   <div></p><b>You have not claimed the following expense. Either you can postpone it or system will write-off it upon submitting the DA and you cannot claim it again</b></p></div>

 <div class="panel panel-default">
   <div class="">
    <div class="table-responsive ">
     <table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th >Expense Type</th>
        <th >Expense</th>
		<th >USD</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(trIndex, row) in pendingList">
        
        <td ng-if="(row.tcAmount > 0)"><selectivity list="expenseTypeList"
										property="row.expenseType" id="expenseType{{trIndex}}"
										object="tempDropDownObj"
										disabled="true">
									ng-model="row.expenseType" 
									></selectivity></td>
								<td ng-if="(row.tcAmount > 0)" class="expense-cell"><selectivity list="expenseListPopup" property="row.expense"
										ng-if="row.expenseType=='EC005'" id="expense{{trIndex}}"
										object="tempDropDownObj"
										disabled="true">
									ng-model="row.expense" 
									></selectivity> <input
									type="text" class="form-control input-sm" ng-if="row.expenseType!='EC005'"
									id="refId{{trIndex}}" 
									data-ng-model="row.expense" disabled /></td>

<td ng-if="(row.tcAmount > 0)">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
											ng-if="row.expenseType=='EC005'"	 ng-model="row.bcAmount"
											 disabled>
<input type="text" class="form-control input-sm text-right"
											ng-if="row.expenseType!='EC005'"	 ng-model="row.bcAmount"
											 disabled>
										</div>
										
									</div>
								</td>
      
       </tr>
</tbody>
<tbody
							ng-repeat="(trIndex, rowOpr) in pendingOprList"
							>
							<tr ng-if="(rowOpr.tcAmountOpr > 0) || ((disbursementAccount.portCode.indexOf('KICT')>0 || disbursementAccount.portCode.indexOf('PICT')>0 || disbursementAccount.portCode.indexOf('KGTL')>0 || disbursementAccount.portCode.indexOf('SAPT')>0) && rowOpr.expenseTypeOpr=='EC010')">

							
							<td><selectivity list="OperationexpenseTypeList"
										property="rowOpr.expenseTypeOpr"
										id="expenseTypeOpr{{trIndex}}" object="tempDropDownObj"
										disabled="true">
									ng-model="row.expenseType" name ="expenseType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense Type)'}}" ></selectivity></td>



								<td ng-if="isEdit!='true'" class="expense-cell"><selectivity
										list="expenseListOpr" property="rowOpr.expenseOpr"
										ng-if="isExpSelOpr" id="expenseOpr{{trIndex}}"
										disabled="true">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}"></selectivity> <input
									type="text" class="form-control input-sm" ng-if="isExpTextOpr"
									id="refIdOpr{{trIndex}}" name="refIdOpr{{trIndex}}"
									data-ng-model="rowOpr.expenseOpr" disabled /></td>


<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												 ng-model="rowOpr.bcAmountOpr"
											 readOnly>
										</div>
										
									</div>
								</td>
							
							</tr>

      </tbody>
     </table>
    </div>
   </div> <!-- /panel-body -->
  </div>


   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="finalSaveOriginal()">
       <i class="fa fa-check"></i>
        Continue to Submit the DA
      </button>
      <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
       <i class="fa fa-close"></i>
        Cancel
      </button>
     </div>
    </div>
   </div>
  </div>
 </div>
</div>

</script>
 
 
 <script type="text/ng-template" id="daPendingPopUpEdit"> 

<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-heading font-bold">CONFIRMATION</div>
  <div class="panel-body">
   <div></p><b>You have not claimed the following expense. Either you can postpone it or system will write-off it upon submitting the DA and you cannot claim it again</b></p></div>

 <div class="panel panel-default">
   <div class="">
    <div class="table-responsive ">
     <table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th >Expense Type</th>
        <th >Expense</th>
		<th >USD</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(trIndex, row) in pendingList">
        
        <td ng-if="(row.tcAmount > 0)"><selectivity list="expenseTypeList"
										property="row.expenseType" id="expenseType{{trIndex}}"
										object="tempDropDownObj"
										disabled="true">
									ng-model="row.expenseType" 
									></selectivity></td>
								<td ng-if="(row.tcAmount > 0)" class="expense-cell"><selectivity list="expenseListPopup" property="row.expense"
										ng-if="row.expenseType=='EC005'" id="expense{{trIndex}}"
										object="tempDropDownObj"
										disabled="true">
									ng-model="row.expense" 
									></selectivity> <input
									type="text" class="form-control input-sm" ng-if="row.expenseType!='EC005'"
									id="refId{{trIndex}}" 
									data-ng-model="row.expense" disabled /></td>

<td ng-if="(row.tcAmount > 0)">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
											ng-if="row.expenseType=='EC005'"	 ng-model="row.bcAmount"
											 readOnly>
<input type="text" class="form-control input-sm text-right"
											ng-if="row.expenseType!='EC005'"	 ng-model="row.bcAmount"
											 readOnly>
										</div>
										
									</div>
								</td>
      
       </tr>
</tbody>
<tbody
							ng-repeat="(trIndex, rowOpr) in pendingOprList"
							>
							<tr ng-if="(rowOpr.tcAmountOpr > 0) || ((disbursementAccount.portCode.indexOf('KICT')>0 || disbursementAccount.portCode.indexOf('PICT')>0 || disbursementAccount.portCode.indexOf('KGTL')>0 || disbursementAccount.portCode.indexOf('SAPT')>0) && rowOpr.expenseTypeOpr=='EC010')">

							
							<td><selectivity list="OperationexpenseTypeList"
										property="rowOpr.expenseTypeOpr"
										id="expenseTypeOpr{{trIndex}}" object="tempDropDownObj"
										disabled="true">
									ng-model="row.expenseType" name ="expenseType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense Type)'}}" ></selectivity></td>



								<td ng-if="isEdit!='true'" class="expense-cell"><selectivity
										list="expenseListOpr" property="rowOpr.expenseOpr"
										ng-if="isExpSelOpr" id="expenseOpr{{trIndex}}"
										disabled="true">
									ng-model="row.expense" name ="expense{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Expense)'}}"></selectivity> <input
									type="text" class="form-control input-sm" ng-if="isExpTextOpr"
									id="refIdOpr{{trIndex}}" name="refIdOpr{{trIndex}}"
									data-ng-model="rowOpr.expenseOpr" disabled /></td>


<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												 ng-model="rowOpr.bcAmountOpr"
											 readOnly>
										</div>
										
									</div>
								</td>
							
							</tr>

      </tbody>
     </table>
    </div>
   </div> <!-- /panel-body -->
  </div>


   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="finalUpdateOriginal()">
       <i class="fa fa-check"></i>
        Continue to Submit the DA
      </button>
      <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
       <i class="fa fa-close"></i>
        Cancel
      </button>
     </div>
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
 
 <script type="text/ng-template" id="PORT CHANGE CHARGE">  
 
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
		<td align="center">{{charges.twentyTues}}</td>
		<td align="center">{{charges.d20pcc}}</td>	
        <td align="center">{{charges.totTwentyPcc}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">40 Con</td>
		<td align="center">{{charges.fourtyTues}}</td>
		<td align="center">{{charges.d40pcc}}</td>
        <td align="center">{{charges.totFourtyPcc}}</td>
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
     <script type="text/ng-template" id="FREIGHT TAX">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Charges Info </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>POL</th>
        <th>POD</th>
        <th>LOADING ID</th>
		<th>20's</th>
		<th>40's</th>
		<th>TOTAL TEUS</th>
		<th>Rate</th>
		<th>Sector Wise Rate</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>{{charges.pol}}</td>
		<td>{{charges.pod}}</td>
		<td>{{charges.loading_id}}</td>
		<td class="text-right">{{charges.twenty_s}}</td>
		<td class="text-right">{{charges.forty_s}}</td>
		<td class="text-right">{{charges.no_of_teus}}</td>
		<td class="text-right">{{charges.tax_rate}}</td>
		<td class="text-right">{{charges.sector_wise_rate | number:2}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
<div class="col-sm-12 col-md-6 col-lg-7 col-md-offset-2 col-lg-offset-5 padding-top-10">
		<label class="col-md-8 text-right padding-top-5"><b>Total Sector Wise Rate:</b></label>
		<div class="col-md-4 padding-left-0">
			<input class="text-right" class="form-control input-sm" ng-model="totalteus" disabled>
		</div>
	</div>
<div class="col-sm-12 col-md-6 col-lg-7 col-md-offset-2 col-lg-offset-5 padding-top-10">
		<label class="col-md-8 text-right padding-top-5"><b>Invoice Amount:</b></label>
		<div class="col-md-4 padding-left-0">
			<input class="text-right" class="form-control input-sm" ng-model="invoiceAmtDouble | number:2" disabled>
		</div>
	</div>
<div class="col-sm-12 col-md-6 col-lg-7 col-md-offset-2 col-lg-offset-5 padding-top-10">
		<label class="col-md-8 text-right padding-top-5"><b>TotalAmount* (Total Sector Wise Rate+Invoice Amount):</b></label>
		<div class="col-md-4 padding-left-0">
			<input class="text-right" class="form-control input-sm" ng-model="totalAmount | number:2" disabled>
		</div>
	</div>
<div class="col-sm-12 col-md-6 col-lg-7 col-md-offset-2 col-lg-offset-5 padding-top-10">
		<label class="col-md-8 text-right padding-top-5"><b>FreightTax Amount* (TotalAmount*1.5%):</b></label>
		<div class="col-md-4 padding-left-0">
			<input class="text-right" class="form-control input-sm" ng-model="freightTaxAmt | number:2" disabled>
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
 
 <script type="text/ng-template" id="STATE AGENT EMPTY MONITORING">  
 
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
		<td align="center">{{charges.totalM20Tues}}</td>
		<td align="center">{{charges.rate}}</td>	
        <td align="center">{{charges.totEmptyTwenty}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">40 Con</td>
		<td align="center">{{charges.totalM40Tues}}</td>
		<td align="center">{{charges.rate}}</td>
        <td align="center">{{charges.totEmptyFourty}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">45 Con</td>
		<td align="center">{{charges.totalM45Tues}}</td>
		<td align="center">{{charges.rate}}</td>
        <td align="center">{{charges.totEmptyFourtyFive}}</td>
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
 