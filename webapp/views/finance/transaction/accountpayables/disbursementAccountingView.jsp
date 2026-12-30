<style>
.table td {
	padding: 3px !important;
}

table.dataTable thead .sorting:after {
	content: "";
}

.input-group-addon {
	display: none !important;
}

.form-control {
	background-color: white !important;
	border: 0px !important;
}

.b-grey {
	border: 0px !important;
}

.form-label-control {
	line-height: 35px;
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
							<div class="form-group" ng-if="true" ng-hide="true">
								<label class="col-md-4 control-label bold"> Disbursement
									Code </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label">{{disbursementAccount.disbursemnetCode}}</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label bold">Agent </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.supplierName}}</label>
									<!--   <selectivity  list="supplierList" property="disbursementAccount.supplierCode" ng-model="disbursementAccount.supplierCode" id="supplierCode"  name="supplierCode" object="tempDropDownObj" validation="required" friendly-name="Supplier" form-name="disbursementAccountForm"></selectivity> -->
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label bold">Disbursement
									Date </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.disdisbursemnetDate}}</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label bold">Vessel </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.vesselName}}</label>

									<!-- <selectivity  list="vesselList" property="disbursementAccount.vesselCode" ng-model="disbursementAccount.vesselCode" id="vesselCode" name="vesselCode" object="tempDropDownObj" validation="required" friendly-name="Vessel" form-name="disbursementAccountForm"></selectivity> -->

								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword" class="control-label bold col-md-4">
									Slot A/C </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.slotAccName}}</label>
									<!-- <selectivity  list="slotAccList" property="disbursementAccount.slotAccCode" ng-model="disbursementAccount.slotAccCode" id="slotAccCode" name="slotAccCode"  validation="required" friendly-name="Slot A/C" form-name="disbursementAccountForm"></selectivity> -->
								</div>
							</div>

							<!--        
            				 <div class="form-group">
	        					 <label class="col-md-4 control-label bold">Party Invoice No.
                                 </label>
	                             <div class="col-md-5">
                                  <label class="col-md-1 control-label text-nowrap " >{{disbursementAccount.partyInvoiceNo}}</label>
		                             <input type="text" class="form-control input-sm" name="partyInvoiceNo"  ng-model="disbursementAccount.partyInvoiceNo"  
		                             validation="required" friendly-name="Party Invoice No." form-name="disbursementAccountForm" id="partyInvoiceNo">
	                             </div>
                            </div>  
                            <div class="form-group">
                              <label class="col-md-4 control-label bold">Purchase No.
                               </label>
                              <div class="col-md-5">
                               <label class="col-md-1 control-label text-nowrap " >{{disbursementAccount.purchaseNo}}</label>
                               <input type="text" class="form-control input-sm" name="purchaseNo"  ng-model="disbursementAccount.purchaseNo"  
                               id="purchaseNo">
                              </div>
                            </div>   -->
							<div class="form-group">
								<label class="col-md-4 control-label bold">Currency </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.currencyCode}}</label>
									<!--       <selectivity  list="currencyList" property="disbursementAccount.currencyCode" ng-model="disbursementAccount.currencyCode" id="currencyCode"  name="currencyCode" object="tempDropDownObj" validation="required" friendly-name="Currency" form-name="disbursementAccountForm"></selectivity> -->
								</div>
							</div>
							<!-- <div class="form-group">
                              <label class="col-md-4 control-label bold">Description
                                 </label>
                              <div class="col-md-5">
                              <label class="col-md-1 control-label text-nowrap " >{{disbursementAccount.description}}</label>
                               <textarea ng-model="disbursementAccount.description" name="description" class="custom-scroll width_100" rows="2" 
                                     id="description"></textarea>
                              </div>
                            </div> -->
							<div class="form-group">
								<label class="col-md-4 control-label bold">Arrival Date
								</label>
								<div class="col-md-5">

									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.arrivalDate}}</label>
									<!-- <div class='input-group date datetimepick'> <input type="text" class="form-control" ng-model="disbursementAccount.arrivalDate" placeholder="dd/mm/yyyy" id="arrivalDate" name="arrivalDate"
                                   value="{{disbursementAccount.arrivalDate}}" validation="required" friendly-name="Arrival Date" form-name="disbursementAccountForm" /> <span class="input-group-addon"> <span
                                   class="glyphicon glyphicon-calendar"> </span> 
                                  </span> </div> -->

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label bold">GRT </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.grt}}</label>
									<!-- <input type="text" class="form-control input-sm" name="grt"  ng-model="disbursementAccount.grt"  
                                 id="grt"> -->
								</div>
							</div>
							<!-- <div class="form-group">
								<label class="col-md-4 control-label bold">Uploaded File
								</label>
								<div class="col-md-7">
									<div class=""
										ng-repeat="(tIndex, filelist) in disbursementAccount.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{disbursementAccount.disbursemnetCode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
											ng-click="downloadNewFile(tIndex)" style="color: green">{{filelist.filename}}</a>

									</div>

								</div>
							</div> -->
							
							
					
							
							<div class="form-group" ng-if="isEdit=='true'">
								<label class="col-md-4 control-label"> Upload  file</label>
								<div class="col-md-7">
									<div class="input-group">


										<input type="file" class="form-control input-sm ng-pristine ng-valid ng-touched" 
											friendly-name="File Upload" name="excelfile"
											ng-model="excelfile" form-name="disbursementAccountForm"
											onchange="angular.element(this).scope().uploadFile(this)" />
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File"> Add File
												<!-- <i class="fa fa-plus"></i> -->
											</button>
										</span>
									</div>

									<div class="" ng-repeat="(tIndex, filelist) in disbursementAccount.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{disbursementAccount.disbursemnetCode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
<!-- 										<div ng-if="filelist.disbursementid!=''">
 -->											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
												
											<span ng-if="disbursementAccount.dtlstatus == 'P'">
												
												<button class="btn btn-default input-sm" type="button" 
												ng-click="deleteuploadfiles(disbursementAccount.disbursemnetCode,filelist.filename)"
												 data-toggle="tooltip" title="Delete file"> 
												<i class="fa fa-trash"></i>
											</button>  
											</span>
											
											
												
<!-- 										</div>
 -->
                                              


									</div>
										
						
								</div>
							</div>
							
							
							
							
							
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label bold"> Company Code

								</label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap">{{disbursementAccount.companyName}}</label>
								</div>
							</div>
							<!--  <div class="form-group">
                               <label class="col-md-4 control-label bold">Type</label>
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
								<label class="col-md-4 control-label bold">Month/Year </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap">{{disbursementAccount.monthOfYear}}
										- {{disbursementAccount.year}}</label>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label bold">Voyage </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.voyageNo}}</label>
									<!--  <selectivity  list="voyageList" property="disbursementAccount.voyageNo" ng-model="disbursementAccount.voyageNo" id="voyageNo"  name="voyageNo" validation="required" friendly-name="Voyage" form-name="disbursementAccountForm"></selectivity> -->
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label bold">Port </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.portCode}}</label>
									<!--  <selectivity  list="portList" property="disbursementAccount.portCode" ng-model="disbursementAccount.portCode" id="portCode" name="portCode" object="tempDropDownObj" validation="required" friendly-name="Port" form-name="disbursementAccountForm"></selectivity> -->
								</div>

							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label bold">Sector </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.sectorCode}}</label>
									<!--  <selectivity  list="portList" property="disbursementAccount.portCode" ng-model="disbursementAccount.portCode" id="portCode" name="portCode" object="tempDropDownObj" validation="required" friendly-name="Port" form-name="disbursementAccountForm"></selectivity> -->
								</div>

							</div>


							<!-- <div class="form-group">
        						<label class="col-md-4 control-label bold">Party Invoice Date
         							
        						</label>
        						<div class="col-md-5">
                                   <label class="col-md-1 control-label text-nowrap " >{{disbursementAccount.partyInvoiceDate}}</label>
                               <div class='input-group date datetimepick'>
                                 <input type="text" class="form-control" ng-model="disbursementAccount.partyInvoiceDate" placeholder="dd/mm/yyyy" id="partyInvoiceDate" name="partyInvoiceDate" validation="required" friendly-name="Party Invoice Date" form-name="disbursementAccountForm"
                                   value="{{disbursementAccount.partyInvoiceDate}}" /> <span class="input-group-addon"> <span
                                   class="glyphicon glyphicon-calendar"> </span>
                                  </span>
                                </div>
	         					       						
        						</div>
       						</div>
                            <div class="form-group">
                             <label class="col-md-4 control-label bold">Due Date
                               
                             </label>
                             <div class="col-md-5">
                              <label class="col-md-1 control-label text-nowrap " >{{disbursementAccount.dueDate}}</label>
                             <div class='input-group date datetimepick'>
                                 <input type="text" class="form-control" ng-model="disbursementAccount.dueDate" placeholder="dd/mm/yyyy" id="dueDate"
                                   value="{{disbursementAccount.dueDate}}" /> <span class="input-group-addon"> <span
                                   class="glyphicon glyphicon-calendar"> </span>
                                  </span>
                                </div>
                             </div>
                            </div> -->
							<div class="form-group">
								<label class="col-md-4 control-label bold">Exchange Rate

								</label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.exchangeRate}}</label>
									<!-- <input type="text" class="form-control input-sm text-right" name="exchangeRate"  ng-model="disbursementAccount.exchangeRate" 
                               validation="required" friendly-name="Exchange Rate" form-name="disbursementAccountForm" id="exchangeRate"> -->
								</div>
							</div>

							<!--   <div class="form-group">
                             <label class="col-md-4 control-label bold">Amount TC
                             </label>
                             <div class="col-md-5">
                            <label class="col-md-1 control-label text-nowrap " >{{disbursementAccount.amountLocal}}</label>
                                <input type="text" class="form-control input-sm text-right" ng-model="disbursementAccount.amountLocal"
                               name="amountLocal" ng-keyup="amountLocalCalculation(disbursementAccount.amountLocal)" form-name="disbursementAccountForm" 
                               validation="numeric|required" ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" friendly-name="Amount TC" >            
                             </div>
                            </div>
                             <div class="form-group">
                             <label class="col-md-4 control-label bold">Amount BC
                             </label>
                             <div class="col-md-5">
                            <label class="col-md-1 control-label text-nowrap " >{{disbursementAccount.amountUsd}}</label>
                                 <input type="text" class="form-control input-sm text-right" ng-model="disbursementAccount.amountUsd"
                               name="amountUsd" ng-keyup="amountCalculation(disbursementAccount.amountUsd)" form-name="disbursementAccountForm" 
                               validation="numeric|required" ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" friendly-name="Amount BC" >                
                             </div>
                            </div> -->
							<div class="form-group">
								<label class="col-md-4 control-label bold">Sailed Date </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.sailedDate}}</label>
									<!-- <div class='input-group date datetimepick'>
                                 <input type="text" class="form-control" ng-model="disbursementAccount.sailedDate" placeholder="dd/mm/yyyy" id="sailedDate"
                                   value="{{disbursementAccount.sailedDate}}" /> <span class="input-group-addon"> <span
                                   class="glyphicon glyphicon-calendar"> </span>
                                  </span>
                                </div>  -->
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label bold">NRT </label>
								<div class="col-md-5">
									<label class="col-md-1 control-label text-nowrap ">{{disbursementAccount.nrt}}</label>
									<!-- <input type="text" class="form-control input-sm" name="nrt"  ng-model="disbursementAccount.nrt" 
                               id="nrt">   -->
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
										<div class="col-xs-12">{{row.buttonOperation}}</div>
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
				
				<div class="table-responsive">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<!-- <th colspan=1 class="width_1"><label
									class="i-checks m-b-none"> <input type="checkbox"
										name="post[]" ng-model="selectall"
										ng-click="selectAll(selectall)"> <i></i>
								</label></th> -->
								<!-- <th colspan=1  class="width_1 text-center">SI.No</th> -->
								<!-- <th colspan=1 class="width_13 text-center">Expense Type</label></th> -->
								<th colspan=1 class="width_13 text-center">Expense</label></th>
								<!-- <th colspan=1  class="width_13 text-center">Company</label></th> -->
								<th colspan=1 class="width_13 text-center" ng-if="!isAgent1">Account Name</label></th>
								<!--  <th colspan=1  class="width_10 text-center">Sub Account Code</th> -->
								<!-- <th colspan=1  class="width_10 text-center">Short Details</label></th> -->
								<th colspan=1 class="width_10 text-center">Invoice No.</th>
								<th colspan=1 class="width_10 text-center" ng-if="!isAgent1">Vendor</th>
								<!-- <th colspan=1 class="width_8 text-center">Party Name</th> -->
								<th colspan=1 class=" width_6 text-center">Currency</label></th>
								<th colspan=1 class=" width_6 text-center">Rate</label></th>

								<th colspan=1 class="width_8 text-center">Actual TC Amt</label></th>
								<th colspan=1 class="width_8 text-center">Actual BC Amt </label></th>


								<!-- <th colspan=1 class="width_6 text-center">TC Amt</label></th>
								<th colspan=1 class="width_8 text-center">BC Amt
									({{companyCurrency}})</label>
								</th> -->
								
								<!-- <th colspan=1 class="width_8 text-center" ng-if="!isAgent1">Estimated TC Amt</label></th>
								<th colspan=1 class="width_8 text-center" ng-if="!isAgent1">Estimated BC Amt </label></th> -->
								
								<th colspan=1 class="width_4 text-center">Remarks</label></th>
								<th colspan=1 class="width_3 text-center">DA Code</label></th>
								<th colspan=1 class="width_3 text-center" ng-if="!isAgent1">PCN Ref No.</th>
								<!--  <th  colspan=1 class="width_1"></th> -->
							</tr>
						</thead>
						
						<th style="background-color:lightblue;text-align: center;" colspan="14">AGENCY CHARGES</th>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables"
							ng-controller="tableCtrl">
							<tr ng-if="row.tcAmount>0 && row.expenseType =='EC005'">

								<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqId{{trIndex}}" name="dtlSeqId{{trIndex}}"
												data-ng-model="row.dtlSeqId" />
										</div>
									</div>
								</td>

								<td><selectivity list="expenseList" property="row.expense"
										id="expense{{trIndex}}" object="tempDropDownObj"
										ng-if="row.expenseType!='EC001'" ng-model="row.expense"
										name="expense{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + 'Expense)'}}"
										form-name="disbursementAccountForm" disabled="true">

									</selectivity> <input type="text" class="form-control input-sm"
									ng-if="row.expenseType=='EC001'" id="expense{{trIndex}}"
									name="expense{{trIndex}}" data-ng-model="row.expense"
									disabled="true" /></td>

								<td ng-if="!isAgent1"><selectivity list="accountList"
										property="row.accountHeadCode" id="accountHeadCode{{trIndex}}"
										object="account" ng-model="row.accountHeadCode"
										name="accountHeadCode{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + '(Account Head)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="invoiceNo{{trIndex}}" name="invoiceNo{{trIndex}}"
												data-ng-model="row.invoiceNo" disabled="true" />
										</div>
									</div>
								</td>
								<td class="width_10" ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="vendorCode{{trIndex}}" name="vendorCode{{trIndex}}"
												data-ng-model="row.vendorCode" disabled="true" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											{{row.currency}}
											</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">{{row.exchangeRate}}
											</label>
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.actualtcAmount | number:2}} </label>
											</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.actualbcAmount | number:2}} </label>
											</div>
									</div>
								</td>
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="remarks{{trIndex}}" name="remarks{{trIndex}}"
												data-ng-model="row.remarks" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-center ">
												{{row.daCode}} </label>

										</div>
									</div>
								</td>

								<td class="width_5"
									ng-if="((disbursementAccount.supplierCode=='VGLO0006' ||disbursementAccount.supplierCode=='VGLO0004') && !isAgent1)">
									<div>

										<a ng-click="printdebitNote(row.debitNoteNumber)"> <span
											style="color: blue;" tooltip="DebitNoteNo"
											title="DebitNoteNo" class="tool-tip-span font-blue"
											ng-bind="row.debitNoteNumber"></span>
										</a>

									</div>
								</td>
							</tr>

							<tr ng-show="disbursementAccount.indiaPort" ng-if="row.expenseType =='EC005'">
								<!-- <td><label class="i-checks m-b-none"> <label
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
												ng-click="chkIndTax(row)" ng-disabled="true">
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
								<td colspan="2" ng-if="isGST && row.isInterState"></td>
								<td></td>
								<!-- <td></td> -->
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" /> -->
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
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

								<!-- <td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td> -->
							</tr>
						</tbody>
						
						
						<!-- ADDED BY SUGAND DA RELATED CHANGES -->

						<tbody>
							<tr>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>

								<td>


									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-13 control-label">Agency Total</label>

										</div>
									</div>
								</td>

								<td>


									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												style="width: 100px" ng-model="agencytcWOT | number:2"
												readonly name="TC Total" placeholder="0.0">

										</div>
									</div>
								</td>
								<td>


									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												style="width: 100px" ng-model="agencybcWOT | number:2"
												readonly name="TC Total" placeholder="0.0">

										</div>
									</div>
								</td>

							</tr>

							<tr
								ng-if="disbursementAccount.indiaPort">
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>

								<td>


									<div class="row">
										<div class="col-xs-12">
											<label ng-if="disbursementAccount.indiaPort"
												class="col-md-13 control-label">GST Total</label>
										</div>
									</div>
								</td>

								<td>


									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												style="width: 100px" ng-model="agencytcTax | number:2" readonly
												name="TC Total" placeholder="0.0">

										</div>
									</div>
								</td>
								<td>


									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												style="width: 100px" ng-model="agencybcTax | number:2" readonly
												name="TC Total" placeholder="0.0">

										</div>
									</div>
								</td>
								<!-- <td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencytcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="agencybcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td> -->




							</tr>


							<tr
								ng-if="disbursementAccount.indiaPort">
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>

								<td>


									<div class="row">
										<div class="col-xs-12">
											<label ng-if="disbursementAccount.indiaPort"
												class="col-md-13 control-label" style="width: 130px;">Agency
												Total with GST </label>
										</div>
									</div>
								</td>

								<td>


									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												style="width: 100px"
												ng-model="disbursementAccount.totalActualAgencyTCAmount | number:2"
												readonly name="TC Total" placeholder="0.0">

										</div>
									</div>
								</td>
								<td>


									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												style="width: 100px"
												ng-model="disbursementAccount.totalActualAgencyBCAmount | number:2"
												readonly name="TC Total" placeholder="0.0">

										</div>
									</div>
								</td>
								<!-- <td>	
		
		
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
								</td> -->




							</tr>
						</tbody>

						<!-- END -->

                       <!-- PORT EXPENSES BY SUGAND-->
						<th style="background-color:lightblue;text-align: center;" colspan="14">MARINE CHARGES</th>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables"
							ng-controller="tableCtrl">
						<tr ng-if="row.tcAmount>0 && (row.chargeExpType =='PORT EXPENSES' || row.chargeExpType == null || row.chargeExpType =='' || row.chargeExpType ==undefined) && row.expenseType =='EC001'">	
							
							<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqId{{trIndex}}" name="dtlSeqId{{trIndex}}"
												data-ng-model="row.dtlSeqId" />
										</div>
									</div>
								</td>

								<td><selectivity list="expenseList" property="row.expense"
										id="expense{{trIndex}}" object="tempDropDownObj"
										ng-if="row.expenseType!='EC001'" ng-model="row.expense"
										name="expense{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + 'Expense)'}}"
										form-name="disbursementAccountForm" disabled="true">

									</selectivity> <input type="text" class="form-control input-sm"
									ng-if="row.expenseType=='EC001'" id="expense{{trIndex}}"
									name="expense{{trIndex}}" data-ng-model="row.expense"
									disabled="true" /></td>

								<td ng-if="!isAgent1"><selectivity list="accountList"
										property="row.accountHeadCode" id="accountHeadCode{{trIndex}}"
										object="account" ng-model="row.accountHeadCode"
										name="accountHeadCode{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + '(Account Head)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="invoiceNo{{trIndex}}" name="invoiceNo{{trIndex}}"
												data-ng-model="row.invoiceNo" disabled="true" />
										</div>
									</div>
								</td>
								<td class="width_10" ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="vendorCode{{trIndex}}" name="vendorCode{{trIndex}}"
												data-ng-model="row.vendorCode" disabled="true" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											{{row.currency}}
											</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">{{row.exchangeRate}}
											</label>
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.actualtcAmount | number:2}} </label>
											</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.actualbcAmount | number:2}} </label>
											</div>
									</div>
								</td>
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="remarks{{trIndex}}" name="remarks{{trIndex}}"
												data-ng-model="row.remarks" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-center ">
												{{row.daCode}} </label>

										</div>
									</div>
								</td>

								<td class="width_5"
									ng-if="((disbursementAccount.supplierCode=='VGLO0006' ||disbursementAccount.supplierCode=='VGLO0004') && !isAgent1)">
									<div>

										<a ng-click="printdebitNote(row.debitNoteNumber)"> <span
											style="color: blue;" tooltip="DebitNoteNo"
											title="DebitNoteNo" class="tool-tip-span font-blue"
											ng-bind="row.debitNoteNumber"></span>
										</a>

									</div>
								</td>
						 </tr>	
						 <tr ng-show="disbursementAccount.indiaPort" ng-if="row.expenseType =='EC001' && (row.chargeExpType =='PORT EXPENSES' || row.chargeExpType == null || row.chargeExpType =='' || row.chargeExpType ==undefined)">
								<!-- <td><label class="i-checks m-b-none"> <label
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
												ng-click="chkIndTax(row)" ng-disabled="true">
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
								<td colspan="2" ng-if="isGST && row.isInterState"></td>
								<td></td>
								<!-- <td></td> -->
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" /> -->
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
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

								<!-- <td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td> -->
							</tr>
						</tbody>

						<!-- ADDED BY SUGAND - DA RELATED CHANGES -->
						<tbody>

							<tr>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>

								<td>


									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-13 control-label">Port Total</label>

										</div>
									</div>
								</td>

								<td>


									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												style="width: 100px" ng-model="porttcWOT | number:2"
												readonly name="TC Total" placeholder="0.0">

										</div>
									</div>
								</td>
								<td>


									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												style="width: 100px" ng-model="portbcWOT | number:2"
												readonly name="TC Total" placeholder="0.0">

										</div>
									</div>
								</td>
								<!-- <td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="porttcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="portbcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td> -->




							</tr>

							<tr
								ng-if="disbursementAccount.indiaPort">
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>

								<td>


									<div class="row">
										<div class="col-xs-12">
											<label ng-if="disbursementAccount.indiaPort"
												class="col-md-13 control-label">GST Total</label>
										</div>
									</div>
								</td>

								<td>


									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												style="width: 100px" ng-model="porttcTax | number:2" readonly
												name="TC Total" placeholder="0.0">

										</div>
									</div>
								</td>
								<td>


									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												style="width: 100px" ng-model="portbcTax | number:2" readonly
												name="TC Total" placeholder="0.0">

										</div>
									</div>
								</td>
								<!-- <td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="porttcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="portbcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td> -->




							</tr>





							<tr
								ng-if="disbursementAccount.indiaPort">
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12"></div>
									</div>
								</td>

								<td>


									<div class="row">
										<div class="col-xs-12">
											<label ng-if="disbursementAccount.indiaPort"
												class="col-md-13 control-label">Port Total with GST
											</label>
										</div>
									</div>
								</td>

								<td>


									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												style="width: 100px"
												ng-model="disbursementAccount.totalActualPortTCAmount | number:2"
												readonly name="TC Total" placeholder="0.0">

										</div>
									</div>
								</td>
								<td>


									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												style="width: 100px"
												ng-model="disbursementAccount.totalActualPortBCAmount | number:2"
												readonly name="TC Total" placeholder="0.0">

										</div>
									</div>
								</td>
								<!-- <td>	
		
		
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
								</td> -->




							</tr>
						</tbody>

						<!-- END -->

                        <!-- ADDED BY SUGAND -->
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
												data-ng-model="row.dtlSeqId" />
										</div>
									</div>
								</td>

								<td><selectivity list="expenseList" property="row.expense"
										id="expense{{trIndex}}" object="tempDropDownObj"
										ng-if="row.expenseType!='EC001'" ng-model="row.expense"
										name="expense{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + 'Expense)'}}"
										form-name="disbursementAccountForm" disabled="true">

									</selectivity> <input type="text" class="form-control input-sm"
									ng-if="row.expenseType=='EC001'" id="expense{{trIndex}}"
									name="expense{{trIndex}}" data-ng-model="row.expense"
									disabled="true" /></td>

								<td ng-if="!isAgent1"><selectivity list="accountList"
										property="row.accountHeadCode" id="accountHeadCode{{trIndex}}"
										object="account" ng-model="row.accountHeadCode"
										name="accountHeadCode{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + '(Account Head)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="invoiceNo{{trIndex}}" name="invoiceNo{{trIndex}}"
												data-ng-model="row.invoiceNo" disabled="true" />
										</div>
									</div>
								</td>
								<td class="width_10" ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="vendorCode{{trIndex}}" name="vendorCode{{trIndex}}"
												data-ng-model="row.vendorCode" disabled="true" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											{{row.currency}}
											</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">{{row.exchangeRate}}
											</label>
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.actualtcAmount | number:2}} </label>
											</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.actualbcAmount | number:2}} </label>
											</div>
									</div>
								</td>
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="remarks{{trIndex}}" name="remarks{{trIndex}}"
												data-ng-model="row.remarks" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-center ">
												{{row.daCode}} </label>

										</div>
									</div>
								</td>

								<td class="width_5"
									ng-if="((disbursementAccount.supplierCode=='VGLO0006' ||disbursementAccount.supplierCode=='VGLO0004') && !isAgent1)">
									<div>

										<a ng-click="printdebitNote(row.debitNoteNumber)"> <span
											style="color: blue;" tooltip="DebitNoteNo"
											title="DebitNoteNo" class="tool-tip-span font-blue"
											ng-bind="row.debitNoteNumber"></span>
										</a>

									</div>
								</td>
                        </tr>
                        
							<!-- disbursementAccount.indiaPort -->
							<tr ng-show="disbursementAccount.indiaPort" ng-if="row.expenseType =='EC001' && row.chargeExpType =='TERMINAL/CONTAINER'">
								<!-- <td><label class="i-checks m-b-none"> <label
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
												ng-click="chkIndTax(row)" ng-disabled="true">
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
								<td colspan="2" ng-if="isGST && row.isInterState"></td>
								<td></td>
								<!-- <td></td> -->
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" /> -->
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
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
								<!-- COMMENTED BY SUGAND AS PER BINU ADVISE -->
								<!-- <td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td> -->
							</tr>
                        
                      </tbody> 
 
 <!-- OPERATION EXPENSES IN CREDIT TABLE -->
						
						<tbody
							ng-repeat="(trIndex, rowOpr) in disbursementAccount.operationtables"
							ng-controller="tableCtrl">
							<tr ng-if="rowOpr.tcAmountOpr > 0">
								<!-- <td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="rowOpr.select"><i></i></label></td>  
							  <td><label class="m-b-none" ng-model="row.siNo">{{row.siNo}}</label></td>  
							   <td>
						          <selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
					         </td> -->

								<!-- <td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqIdOpr{{trIndex}}" name="dtlSeqIdOpr{{trIndex}}"
												data-ng-model="rowOpr.dtlSeqIdOpr" />
										</div>
									</div>
								</td> -->

								<!-- <td><selectivity list="OperationexpenseTypeList"
										property="rowOpr.expenseTypeOpr"
										id="expenseTypeOpr{{trIndex}}" object="tempDropDownObj"
										ng-model="rowOpr.expenseTypeOpr"
										name="expenseTypeOpr{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + 'Expense Type)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td> -->
								<td><selectivity list="expenseListOpr"
										property="rowOpr.expenseOpr" id="expenseOpr{{trIndex}}"
										object="tempDropDownObj" ng-model="rowOpr.expenseOpr | number:2"
										name="expenseOpr{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + 'Expense)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>

								<td ng-if="!isAgent1"><selectivity list="accountList"
										property="rowOpr.accountHeadCodeOpr"
										id="accountHeadCodeOpr{{trIndex}}" object="account"
										ng-model="rowOpr.accountHeadCodeOpr"
										name="accountHeadCodeOpr{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + '(Account Head)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="invoiceNoOpr{{trIndex}}" name="invoiceNoOpr{{trIndex}}"
												data-ng-model="rowOpr.invoiceNoOpr" disabled="true"/>
										</div>
									</div>
								</td>
								
								<td class="width_10" ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="vendorCodeOpr{{trIndex}}" name="vendorCodeOpr{{trIndex}}"
												data-ng-model="rowOpr.vendorCodeOpr" disabled="true"/>
										</div>
									</div>
								</td>
								<!-- <td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="refIdOpr{{trIndex}}" name="refIdOpr{{trIndex}}"
												data-ng-model="rowOpr.refIdOpr" />
										</div>
									</div>
								</td> -->

								<td>
									<div class="row">
										<div class="col-xs-12">
											{{rowOpr.currencyOpr}}
											<!--     <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" form-name = "disbursementAccountForm"></selectivity> -->
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">{{rowOpr.exchangeRateOpr}}
											</label>
											<!--   <input type="text" class="form-control input-sm text-right" id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"   ng-keyup="amountCalculationexchange(row.exchangeRate,trIndex,row)"
                      ng-keyup="amountCalculationexchange(row.exchangeRate,trIndex,row)" form-name = "disbursementAccountForm"
                      name="exchangeRate{{trIndex}}" validation="required" friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}"> -->
										</div>
									</div>
								</td>



								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{rowOpr.actualtcAmountOpr | number:2}} </label>
											<!-- <input type="text" class="form-control input-sm text-right" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                      ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}"> -->
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{rowOpr.actualbcAmountOpr | number:2}} </label>
											<!-- <input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
                      ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}"> -->
										</div>
									</div>
								</td>


								<!-- <td>
									<div class="col-xs-12">
										<label class="col-md-12 control-label text-right ">
											{{rowOpr.tcAmountOpr}} </label>
										
									</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{rowOpr.bcAmountOpr}} </label>
											
										</div>
									</div>
								</td> -->
								
								<!-- <td ng-if="!isAgent1">
									<div class="col-xs-12">
										<label class="col-md-12 control-label text-right ">
											{{rowOpr.estTcAmtOpr}} </label>
										
									</div>
									
								</td> -->
								<!-- <td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{rowOpr.estBcAmtOpr}} </label>
											
										</div>
									</div>
								</td> -->
								
								
								<td class="width_5">
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
										<label class="col-md-12 control-label text-center ">
												{{rowOpr.daCodeOpr}} </label>
											
										</div>
									</div>
								</td>
								
								<td class="width_5" ng-if="((disbursementAccount.supplierCode=='VGLO0006' ||disbursementAccount.supplierCode=='VGLO0004')&&!isAgent1)"  >
								
								<div>
								
								 <a ng-click="printdebitNote(rowOpr.debitNoteNumberopr)"> 
									             <span  style="color: blue;" 
									             tooltip="rowOpr.debitNoteNumberopr" title="DebitNoteNo"
									             class="tool-tip-span font-blue" ng-bind="rowOpr.debitNoteNumberopr"></span> 
									             <!-- <i class="fa fa-info-circle text-primary" ng-if="rowOpr.debitNoteNumberopr != null"
																				style="cursor: pointer;" ng-click="printdebitNote(rowOpr.debitNoteNumberopr)"
																				data-toggle="tooltip" data-original-title="{{rowOpr.debitNoteNumberopr}}" tooltip></i> -->
									         </a> 
								
								 				</div>
								 			
												
 								</td>
							</tr>
							<!-- disbursementAccount.indiaPort -->
							<tr ng-show="disbursementAccount.indiaPort">
								<!-- <td><label class="i-checks m-b-none"> <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-false-value="'N'" ng-true-value="'Y'" name="chkIndTaxOpr"
											id="chkIndTaxOpr" ng-model="rowOpr.chkIndTaxOpr"
											ng-click="chkIndTaxOpr(rowOpr)"> <i></i></label></td> -->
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
												ng-model="rowOpr.krishiKalyanTaxOpr | number:2"
												name="krishiKalyanTaxOpr{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								<td></td>
								<td></td>
								<!-- <td ng-if="isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Is Inter-State </label>
										<div class="col-md-3">
											<label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterStateOpr" ng-model="rowOpr.isInterStateOpr"
												ng-click="chkIndTaxOpr(rowOpr)"
												ng-disabled="rowOpr.statusOpr=='A'"> <i></i></label>
										</div>
									</div>
								</td> -->
								<!-- <td colspan="2" ng-if="isGST && rowOpr.isInterStateOpr">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.iGSTOpr" name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td> -->
								<td colspan="2" ng-if="isGST && rowOpr.isInterStateOpr"></td>
								<td></td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.sGSTOpr" name="sGST" ng-disabled="true" /> -->
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label">Tax</label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.cGSTOpr" name="cGSTOpr" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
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
						
						<!-- END -->

                    <!-- ADDED BY SUGAND - DA RELATED CHANGES -->
							<tbody>
							
							<tr>
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td ng-if="!isAgent1">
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
								<td ng-if="!isAgent1">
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
											<label class="col-md-13 control-label" >Terminal Total</label>
												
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
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<!-- <td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="porttcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="portbcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td> -->
						

								
							
							</tr>
							
							<tr ng-if="disbursementAccount.indiaPort">
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td ng-if="!isAgent1">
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
								<td ng-if="!isAgent1">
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
								<!-- <td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="porttcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="portbcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td> -->
						

								
							
							</tr>
							
							
							
							
							
							<tr ng-if="disbursementAccount.indiaPort">
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td ng-if="!isAgent1">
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
								<td ng-if="!isAgent1">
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
											<label ng-if="disbursementAccount.indiaPort" class="col-md-13 control-label" style="width: 140px;">Terminal Total with GST </label>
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
								<!-- <td>	
		
		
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
								</td> -->
						

								
							
							</tr>
							</tbody>
							
							<!-- END -->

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
												data-ng-model="row.dtlSeqId" />
										</div>
									</div>
								</td>

								<td><selectivity list="expenseList" property="row.expense"
										id="expense{{trIndex}}" object="tempDropDownObj"
										ng-if="row.expenseType!='EC001'" ng-model="row.expense"
										name="expense{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + 'Expense)'}}"
										form-name="disbursementAccountForm" disabled="true">

									</selectivity> <input type="text" class="form-control input-sm"
									ng-if="row.expenseType=='EC001'" id="expense{{trIndex}}"
									name="expense{{trIndex}}" data-ng-model="row.expense"
									disabled="true" /></td>

								<td ng-if="!isAgent1"><selectivity list="accountList"
										property="row.accountHeadCode" id="accountHeadCode{{trIndex}}"
										object="account" ng-model="row.accountHeadCode"
										name="accountHeadCode{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + '(Account Head)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="invoiceNo{{trIndex}}" name="invoiceNo{{trIndex}}"
												data-ng-model="row.invoiceNo" disabled="true" />
										</div>
									</div>
								</td>
								<td class="width_10" ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="vendorCode{{trIndex}}" name="vendorCode{{trIndex}}"
												data-ng-model="row.vendorCode" disabled="true" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											{{row.currency}}
											</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">{{row.exchangeRate}}
											</label>
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.actualtcAmount | number:2}} </label>
											</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.actualbcAmount | number:2}} </label>
											</div>
									</div>
								</td>
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="remarks{{trIndex}}" name="remarks{{trIndex}}"
												data-ng-model="row.remarks" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-center ">
												{{row.daCode}} </label>

										</div>
									</div>
								</td>

								<td class="width_5"
									ng-if="((disbursementAccount.supplierCode=='VGLO0006' ||disbursementAccount.supplierCode=='VGLO0004') && !isAgent1)">
									<div>

										<a ng-click="printdebitNote(row.debitNoteNumber)"> <span
											style="color: blue;" tooltip="DebitNoteNo"
											title="DebitNoteNo" class="tool-tip-span font-blue"
											ng-bind="row.debitNoteNumber"></span>
										</a>

									</div>
								</td>
								
                            </tr>
                            
                            <tr ng-show="disbursementAccount.indiaPort" ng-if="row.expenseType =='EC001' && row.chargeExpType =='OTHER EXPENSES'">
								<!-- <td><label class="i-checks m-b-none"> <label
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
												ng-click="chkIndTax(row)" ng-disabled="true">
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
								<td colspan="2" ng-if="isGST && row.isInterState"></td>
								<td></td>
								<!-- <td></td> -->
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" /> -->
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<!-- <input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" /> -->
										</div>
									</div>
								</td>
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

								<!-- <td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td> -->
							</tr>
                         </tbody>  
                         
                         <!-- ADDED BY SUGAND - DA RELATED CHANGES -->
							<tbody>
							
							<tr>
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td ng-if="!isAgent1">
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
								<td ng-if="!isAgent1">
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
											<label class="col-md-13 control-label" >Other Total</label>
												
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
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<!-- <td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="porttcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="portbcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td> -->
						

								
							
							</tr>
							
							<tr ng-if="disbursementAccount.indiaPort">
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td ng-if="!isAgent1">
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
								<td ng-if="!isAgent1">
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
								<!-- <td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="porttcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td>
								<td>	
		
		
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="portbcTaxAsp" readonly
									name="TC Total" placeholder="0.0">
												
										</div>
									</div>
								</td> -->
						

								
							
							</tr>
							
							
							
							
							
							<tr ng-if="disbursementAccount.indiaPort">
						<td>
									<div class="row">
										<div class="col-xs-12">
											
												
										</div>
									</div>
								</td>
								<td ng-if="!isAgent1">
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
								<td ng-if="!isAgent1">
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
								<!-- <td>	
		
		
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
								</td> -->
						

								
							
							</tr>
							</tbody>
							
							<!-- END -->  






						<tr ng-if="gststatus">
						 
						 <td>
								
								<td>
								</td>
								<td>
								</td>
								<td>
								</td>
								<td>
								</td>
									<td>
								</td>
						
				
							<td><label class="col-md-5 control-label">GST </label></td>

						<td>	
								<input type="text" class="form-control input-sm text-right"
									ng-model="disbursementAccount.gstActual | number:2"
									name="TC Total" placeholder="0.0" readonly >
						</td>
							<td>
								<input type="text" class="form-control input-sm text-right"
									ng-model="disbursementAccount.gstlocalActual | number:2" name="BC Total"
									placeholder="0.0" readonly>
							</td>

						<td>	
								<input type="text" class="form-control input-sm text-right"
									ng-model="disbursementAccount.gst | number:2"
									readonly name="TC Total" placeholder="0.0">
							</td>
						<td>	
								<input type="text" class="form-control input-sm text-right"
									ng-model="disbursementAccount.gstlocal | number:2"
									readonly name="BC Total" placeholder="0.0">
						</td>
					

					</tr> 
						
							<!-- <tr>
						
								<td>
								</td>
								<td>
								</td>
								<td ng-if="!isAgent1">
								</td>
								<td>
								</td>
								<td ng-if="!isAgent1">
								</td>
									<td>
								</td>
							
							<td><label class="col-md-5 control-label bold" >Sub Total </label></td>
							<td> 	
								<input type="text" class="form-control input-sm text-right"
									
									ng-model="disbursementAccount.totalActualTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
						</td>
							
								<td>
								<input type="text" class="form-control input-sm text-right"
									ng-model="disbursementAccount.totalActualBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
                            </td>

                            <td>	
								<input type="text" class="form-control input-sm text-right"
									ng-model="disbursementAccount.totalTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</td>
							<td>
								<input type="text" class="form-control input-sm text-right"
									ng-model="disbursementAccount.totalBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
							</td>
							</tr> -->
							
							<tr>
							
						
								<td ng-if="!isAgent1">
										<label class="col-md-5 control-label"></label>
								</td>
								<td ng-if="!isAgent1">
										<label class="col-md-5 control-label"></label>
								</td>
								<td>
										<label class="col-md-5 control-label"></label>
								</td>
								<td>
										<label class="col-md-5 control-label"></label>
								</td>
								<td>
										<label class="col-md-5 control-label"></label>
								</td>
								<td>
										<label class="col-md-5 control-label"><B>GRAND TOTAL</B> </label>
								</td>
							<td>
								<input type="text" class="form-control input-sm text-right"
									style=""
									ng-model="disbursementAccount.grandtotalActualTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
						     </td>
						     <td>
								<input type="text" class="form-control input-sm text-right"
									style=""
									ng-model="disbursementAccount.grandtotalActualBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
						     </td>
						     	<td>
								<label class="col-md-5 control-label"></label>
						     </td>
						     <td>
								<label class="col-md-5 control-label"></label>
						     </td>
						     <!-- COMMENTED BY SUGAND AS PER BINU ADVISE -->
						     	<!-- <td>
								<input type="text" class="form-control input-sm text-right"
									style=""
									ng-model="disbursementAccount.grandtotalTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
						     </td>
						     <td>
								
								<input type="text" class="form-control input-sm text-right"
									style=""
									ng-model="disbursementAccount.grandtotalBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
						     </td> -->
							</tr>
					</table>
					
					
					
					
					<!-- 	<table class="table table-striped b-t b-light">
							<tbody>
							
						
							</tbody>
							</table> -->
					
					<!-- <div class="col-md-12">
						<div class="form-group" >

						</div>

					</div>
					 -->
					<!-- <table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1"></th>
								 <th colspan=1  class="width_1 text-center">SI.No</th>
								<th colspan=1 class="width_13 text-center">Operation
									Expense Type</label>
								</th>
								<th colspan=1 class="width_13 text-center">Expense</label></th>
								<th colspan=1  class="width_13 text-center">Company</label></th>
								<th colspan=1 class="width_13 text-center" ng-if="!isAgent1">Account Name</label></th>
								 <th colspan=1  class="width_10 text-center">Sub Account Code</th>
								<th colspan=1  class="width_10 text-center">Short Details</label></th>
								<th colspan=1 class="width_10 text-center">Invoice No.</th>
								<th colspan=1 class="width_10 text-center" ng-if="!isAgent1">Vendor</th>
								<th colspan=1 class="width_8 text-center">Party Name</th>
								<th colspan=1 class=" width_6 text-center">Currency</label></th>
								<th colspan=1 class=" width_6 text-center">Rate</label></th>

								<th colspan=1 class="width_7 text-center">Actual TC Amt</label></th>
								<th colspan=1 class="width_7 text-center">Actual BC Amt </label></th>


								<th colspan=1 class="width_7 text-center">TC Amt</label></th>
								<th colspan=1 class="width_7 text-center">BC Amt
									({{companyCurrency}})</label>
								</th>
								
								<th colspan=1 class="width_7 text-center" ng-if="!isAgent1">Estimated TC Amt</label></th>
								<th colspan=1 class="width_7 text-center" ng-if="!isAgent1">Estimated BC Amt</label></th>
								<th colspan=1 class="width_4 text-center">Remarks</label></th>
								<th colspan=1 class="width_3 text-center">DA Code</label></th>
								<th colspan=1 class="width_3 text-center" ng-if="!isAgent1">PCN Ref No.</th>
								 <th  colspan=1 class="width_1"></th>
							</tr>
						</thead>
						<tbody
							ng-repeat="(trIndex, rowOpr) in disbursementAccount.operationtables"
							ng-controller="tableCtrl">
							<tr ng-if="rowOpr.tcAmountOpr > 0">
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="rowOpr.select"><i></i></label></td>  
							  <td><label class="m-b-none" ng-model="row.siNo">{{row.siNo}}</label></td>  
							   <td>
						          <selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
					         </td>

								<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqIdOpr{{trIndex}}" name="dtlSeqIdOpr{{trIndex}}"
												data-ng-model="rowOpr.dtlSeqIdOpr" />
										</div>
									</div>
								</td>

								<td><selectivity list="OperationexpenseTypeList"
										property="rowOpr.expenseTypeOpr"
										id="expenseTypeOpr{{trIndex}}" object="tempDropDownObj"
										ng-model="rowOpr.expenseTypeOpr"
										name="expenseTypeOpr{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + 'Expense Type)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>
								<td><selectivity list="expenseListOpr"
										property="rowOpr.expenseOpr" id="expenseOpr{{trIndex}}"
										object="tempDropDownObj" ng-model="rowOpr.expenseOpr"
										name="expenseOpr{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + 'Expense)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>

								<td ng-if="!isAgent1"><selectivity list="accountList"
										property="rowOpr.accountHeadCodeOpr"
										id="accountHeadCodeOpr{{trIndex}}" object="account"
										ng-model="rowOpr.accountHeadCodeOpr"
										name="accountHeadCodeOpr{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + '(Account Head)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="invoiceNoOpr{{trIndex}}" name="invoiceNoOpr{{trIndex}}"
												data-ng-model="rowOpr.invoiceNoOpr" disabled="true"/>
										</div>
									</div>
								</td>
								
								<td class="width_10" ng-if="!isAgent1">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="vendorCodeOpr{{trIndex}}" name="vendorCodeOpr{{trIndex}}"
												data-ng-model="rowOpr.vendorCodeOpr" disabled="true"/>
										</div>
									</div>
								</td>
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="refIdOpr{{trIndex}}" name="refIdOpr{{trIndex}}"
												data-ng-model="rowOpr.refIdOpr" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											{{rowOpr.currencyOpr}}
											    <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" form-name = "disbursementAccountForm"></selectivity>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">{{rowOpr.exchangeRateOpr}}
											</label>
											  <input type="text" class="form-control input-sm text-right" id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"   ng-keyup="amountCalculationexchange(row.exchangeRate,trIndex,row)"
                      ng-keyup="amountCalculationexchange(row.exchangeRate,trIndex,row)" form-name = "disbursementAccountForm"
                      name="exchangeRate{{trIndex}}" validation="required" friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}">
										</div>
									</div>
								</td>



								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{rowOpr.actualtcAmountOpr}} </label>
											<input type="text" class="form-control input-sm text-right" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                      ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{rowOpr.actualbcAmountOpr}} </label>
											<input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
                      ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
										</div>
									</div>
								</td>


								<td>
									<div class="col-xs-12">
										<label class="col-md-12 control-label text-right ">
											{{rowOpr.tcAmountOpr}} </label>
										<input type="text" class="form-control input-sm text-right" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                      ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
									</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{rowOpr.bcAmountOpr}} </label>
											<input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
                      ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
										</div>
									</div>
								</td>
								
								<td ng-if="!isAgent1">
									<div class="col-xs-12">
										<label class="col-md-12 control-label text-right ">
											{{rowOpr.estTcAmtOpr}} </label>
										<input type="text" class="form-control input-sm text-right" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                      ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
									</div>
									
								</td ng-if="!isAgent1">
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{rowOpr.estBcAmtOpr}} </label>
											<input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
                      ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
										</div>
									</div>
								</td>
								
								
								<td class="width_5">
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
										<label class="col-md-12 control-label text-center ">
												{{rowOpr.daCodeOpr}} </label>
											
										</div>
									</div>
								</td>
								
								<td class="width_5" ng-if="((disbursementAccount.supplierCode=='VGLO0006' ||disbursementAccount.supplierCode=='VGLO0004')&&!isAgent1)"  >
								
								<div>
								
								 <a ng-click="printdebitNote(rowOpr.debitNoteNumberopr)"> 
									             <span  style="color: blue;" 
									             tooltip="rowOpr.debitNoteNumberopr" title="DebitNoteNo"
									             class="tool-tip-span font-blue" ng-bind="rowOpr.debitNoteNumberopr"></span> 
									             <i class="fa fa-info-circle text-primary" ng-if="rowOpr.debitNoteNumberopr != null"
																				style="cursor: pointer;" ng-click="printdebitNote(rowOpr.debitNoteNumberopr)"
																				data-toggle="tooltip" data-original-title="{{rowOpr.debitNoteNumberopr}}" tooltip></i>
									         </a> 
								
								 				</div>
								 			
												
 								</td>
							</tr>
							disbursementAccount.indiaPort
							<tr ng-show="disbursementAccount.indiaPort">
								<td><label class="i-checks m-b-none"> <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-false-value="'N'" ng-true-value="'Y'" name="chkIndTaxOpr"
											id="chkIndTaxOpr" ng-model="rowOpr.chkIndTaxOpr"
											ng-click="chkIndTaxOpr(rowOpr)"> <i></i></label></td>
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
												ng-model="rowOpr.krishiKalyanTaxOpr"
												name="krishiKalyanTaxOpr{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								<td></td>
								<td></td>
								<td ng-if="isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Is Inter-State </label>
										<div class="col-md-3">
											<label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterStateOpr" ng-model="rowOpr.isInterStateOpr"
												ng-click="chkIndTaxOpr(rowOpr)"
												ng-disabled="rowOpr.statusOpr=='A'"> <i></i></label>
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
								<td></td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.sGSTOpr" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label">Tax</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.cGSTOpr" name="cGSTOpr" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" />
										</div>
									</div>
								</td>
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
						<tr>
								<td>
								</td>
								
								<td ng-if="!isAgent1">
								</td>
								<td>
								</td>
								<td ng-if="!isAgent1">
								</td>
								<td>
								</td>
								<td>
								</td>
								<td>
									<label class="col-md-5 control-label bold">Sub Total </label>
								</td>
								
									<td>
										
								  <input type="text" class="form-control input-sm text-right"
									style=""
									ng-model="disbursementAccount.totalActualTCAmountOpr | number:2" readonly
									name="TC Total" placeholder="0.0">
								</td>
								
							   <td>
								<input type="text" class="form-control input-sm text-right"
									style=""
									ng-model="disbursementAccount.totalActualBCAmountOpr | number:2" readonly
									name="BC Total" placeholder="0.0">

								</td>
								
									<td>
								<input type="text" class="form-control input-sm text-right"
									style=""
									ng-model="disbursementAccount.totalTCAmountOpr | number:2" readonly
									name="TC Total" placeholder="0.0">
								</td>
								
								
								<td>
								<input type="text" class="form-control input-sm text-right"
									style=""
									ng-model="disbursementAccount.totalBCAmountOpr | number:2" readonly
									name="BC Total" placeholder="0.0">
								</td>
								
							
							</tr>
							<tr>
							
						
								<td ng-if="!isAgent1">
										<label class="col-md-5 control-label"></label>
								</td>
								<td ng-if="!isAgent1">
										<label class="col-md-5 control-label"></label>
								</td>
								<td>
										<label class="col-md-5 control-label"></label>
								</td>
								<td>
										<label class="col-md-5 control-label"></label>
								</td>
								<td>
										<label class="col-md-5 control-label"></label>
								</td>
								<td>
										<label class="col-md-5 control-label"></label>
								</td>
							<td>
								<label class="col-md-5 control-label"><B>GRAND TOTAL</B> </label>
						     </td>
						     <td>
								<input type="text" class="form-control input-sm text-right"
									style=""
									ng-model="disbursementAccount.grandtotalActualTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
						     </td>
						     	<td>
								<input type="text" class="form-control input-sm text-right"
									style=""
									ng-model="disbursementAccount.grandtotalActualBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
						     </td>
						     	<td>
								<input type="text" class="form-control input-sm text-right"
									style=""
									ng-model="disbursementAccount.grandtotalTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
						     </td>
						     <td>
								
								<input type="text" class="form-control input-sm text-right"
									style=""
									ng-model="disbursementAccount.grandtotalBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
						     </td>
							</tr>
							
					</table> -->
					
					
					<!-- total & sub total -->
				
					
					<!-- end total & sub - total  -->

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
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.inBoundLaden}} </label>
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.inBoundLaden40}} </label>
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
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.inBoundEmpty}} </label>
											</div>
										</div>

									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.inBoundEmpty40}} </label>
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
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.outBoundLaden}} </label>
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.outBoundLaden40}} </label>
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
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.outBoundEmpty}} </label>
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.outBoundEmpty40}} </label>
											</div>
										</div>
									</td>
								</tr>
							</tbody>
						</table>
					</div>

				</div>
				<!-- style="pointer-events: none;" -->
				<!-- <div class="table-responsive clear" >
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1"><label
									class="i-checks m-b-none"> <input type="checkbox"
										name="post[]" ng-model="selectall"
										ng-click="selectAll(selectall)"> <i></i>
								</label></th>
								<th colspan=1  class="width_1 text-center">SI.No</th>
								<th colspan=1 class="width_13 text-center">Expense Type</label></th>
								<th colspan=1 class="width_13 text-center">Expense</label></th>
								<th colspan=1  class="width_13 text-center">Company</label></th>
								<th colspan=1 class="width_13 text-center">Account Name</label></th>
								 <th colspan=1  class="width_10 text-center">Sub Account Code</th>
								<th colspan=1  class="width_10 text-center">Short Details</label></th>
								<th colspan=1 class="width_10 text-center">Invoice No.</th>
								<th colspan=1 class="width_10 text-center">Vendor</th>
								<th colspan=1 class="width_8 text-center">Party Name</th>
								<th colspan=1 class=" width_6 text-center">Currency</label></th>
								<th colspan=1 class=" width_6 text-center">Rate</label></th>

								<th colspan=1 class="width_8 text-center">Actual TC Amt</label></th>
								<th colspan=1 class="width_8 text-center">Actual BC Amt </label></th>


								<th colspan=1 class="width_6 text-center">TC Amt</label></th>
								<th colspan=1 class="width_8 text-center">BC Amt
									({{companyCurrency}})</label>
								</th>
								
								<th colspan=1 class="width_8 text-center">Estimated TC Amt</label></th>
								<th colspan=1 class="width_8 text-center">Estimated BC Amt </label></th>
								
								<th colspan=1 class="width_4 text-center">Remarks</label></th>
								<th colspan=1 class="width_8 text-center">DA Code</label></th>
								<th colspan=1 class="width_8 text-center"></label></th>
								 <th  colspan=1 class="width_1"></th>
							</tr>
						</thead>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables"
							ng-controller="tableCtrl">
							<tr>
								<td class=""><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.select"
										ng-disabled="row.rowDisabled" ng-click="selectone(row.select)">
										<i></i> </label></td>
								  <td><label class="m-b-none" ng-model="row.siNo">{{row.siNo}}</label></td>

								<td>
          <selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
         </td>

								<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqId{{trIndex}}" name="dtlSeqId{{trIndex}}"
												data-ng-model="row.dtlSeqId" />
										</div>
									</div>
								</td>
								<td><selectivity list="expenseTypeList"
										property="row.expenseType" id="expenseType{{trIndex}}"
										object="tempDropDownObj" ng-model="row.expenseType"
										name="expenseType{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + 'Expense Type)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>
								<td>
									             <selectivity list="expenseList" property="row.expense" id="expense{{trIndex}}" object="tempDropDownObj"

									              ng-model="row.expense" name ="expense{{trIndex}}" validation="required"
									              friendly-name="{{ 'Row' + $index + 'Expense)'}}" form-name = "disbursementAccountForm"></selectivity>


									<selectivity list="expenseList" property="row.expense"
										id="expense{{trIndex}}" object="tempDropDownObj"
										ng-if="row.expenseType!='EC001'" ng-model="row.expense"
										name="expense{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + 'Expense)'}}"
										form-name="disbursementAccountForm" disabled="true">
										
										</selectivity> <input
									type="text" class="form-control input-sm"
									ng-if="row.expenseType=='EC001'" id="expense{{trIndex}}"
									name="expense{{trIndex}}" data-ng-model="row.expense" disabled="true" />


								</td>
								<td>
              <selectivity list="companyList" property="row.companyCode" id="companyCode{{trIndex}}"
              ng-model="row.companyCode" name ="companyCode{{trIndex}}" validation="required"
              friendly-name="{{ 'Row' + $index + '(Company)'}}" form-name = "disbursementAccountForm"></selectivity>
             </td>

								<td><selectivity list="accountList"
										property="row.accountHeadCode" id="accountHeadCode{{trIndex}}"
										object="account" ng-model="row.accountHeadCode"
										name="accountHeadCode{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + '(Account Head)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>
								<td>
              <selectivity list="row.subAccountCodeList" property="row.subAccountCode" id="subAccountCode{{trIndex}}" object="subAccount" disabled = "!row.isSubAccountCode"></selectivity>
             </td>
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="invoiceNo{{trIndex}}" name="invoiceNo{{trIndex}}"
												data-ng-model="row.invoiceNo" disabled="true"/>
										</div>
									</div>
								</td>
									<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="vendorCode{{trIndex}}" name="vendorCode{{trIndex}}"
												data-ng-model="row.vendorCode" disabled="true"/>
										</div>
									</div>
								</td>
								
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="refId{{trIndex}}" name="refId{{trIndex}}"
												data-ng-model="row.refId" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											{{row.currency}}
											    <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" form-name = "disbursementAccountForm"></selectivity>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">{{row.exchangeRate}}
											</label>
											  <input type="text" class="form-control input-sm text-right" id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"   ng-keyup="amountCalculationexchange(row.exchangeRate,trIndex,row)"
                      ng-keyup="amountCalculationexchange(row.exchangeRate,trIndex,row)" form-name = "disbursementAccountForm"
                      name="exchangeRate{{trIndex}}" validation="required" friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}">
										</div>
									</div>
								</td>



								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.actualtcAmount}} </label>
											<input type="text" class="form-control input-sm text-right" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                      ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.actualbcAmount}} </label>
											<input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
                      ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
										</div>
									</div>
								</td>


								<td>
									<div class="col-xs-12">
										<label class="col-md-12 control-label text-right ">
											{{row.tcAmount}} </label>
										<input type="text" class="form-control input-sm text-right" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                      ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
									</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.bcAmount}} </label>
											<input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
                      ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
										</div>
									</div>
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.estTcAmt}} </label>
											<input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
                      ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
										</div>
									</div>
								</td>
								
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{row.estBcAmt}} </label>
											<input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
                      ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
										</div>
									</div>
								</td>
								
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="remarks{{trIndex}}" name="remarks{{trIndex}}"
												data-ng-model="row.remarks" />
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
	<td class="width_5" ng-if="disbursementAccount.supplierCode=='VGLO0006' ||disbursementAccount.supplierCode=='VGLO0004'"  >
<div>

 <a ng-click="printdebitNote(row.debitNoteNumber)">
	             <span  style="color: blue;" 
	             tooltip="DebitNoteNo" title="DebitNoteNo"
	             class="tool-tip-span font-blue" ng-bind="row.debitNoteNumber"></span>
	        </a> 

 <i class="fa fa-info-circle text-primary" ng-if="row.debitNoteNumber != null"
												style="cursor: pointer;" ng-click="printdebitNote(row.debitNoteNumber)"
												data-toggle="tooltip" data-original-title="{{row.debitNoteNumber}}" tooltip></i>
 				</div>
 			
												
 				</td>
							</tr>
							disbursementAccount.indiaPort
							<tr ng-show="disbursementAccount.indiaPort">
								<td><label class="i-checks m-b-none"> <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-false-value="'N'" ng-true-value="'Y'" name="chkIndTax"
											id="chkIndTax" ng-model="row.chkIndTax"
											ng-click="chkIndTax(row)"> <i></i></label></td>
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
											<label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterState" ng-model="row.isInterState"
												ng-click="chkIndTax(row)" ng-disabled="true">
												<i></i></label>
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && row.isInterState">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-6 control-label">IGST - 18% </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.iGST" name="iGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(IGST)'}}" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && row.isInterState"></td>
								<td></td>
								<td></td>
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.sGST" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !row.isInterState">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="row.cGST" name="cGST" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" />
										</div>
									</div>
								</td>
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
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcTax{{trIndex}}" ng-model="row.tcTaxAsp"
											name="tcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
								<td>
									<div class="padding-top-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcTax{{trIndex}}" ng-model="row.bcTaxAsp"
											name="bcTax{{trIndex}}" ng-disabled="true"
											form-name="disbursementAccountForm">
									</div>

								</td>
							</tr>
						</tbody>
					</table>

					<div class="col-md-12" ng-if="gststatus">
						<div class="form-group">
							<label class="col-md-7 control-label">GST </label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									ng-model="disbursementAccount.gstActual"
									ng-keyup="tcToBcHdrAmtCalculation(disbursementAccount.gstActual)"
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									ng-blur="bcToTcHdrAmtCalculation(disbursementAccount.gstlocalActual)"
									ng-model="disbursementAccount.gstlocalActual" name="BC Total"
									placeholder="0.0">
							</div>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									ng-model="disbursementAccount.gst"
									readonly name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1">
								<input type="text" class="form-control input-sm text-right"
									ng-model="disbursementAccount.gstlocal"
									readonly name="BC Total" placeholder="0.0">
							</div>
						</div>

					</div>

					<div class="form-group">
						<label class="col-md-8 control-label bold">Sub Total </label>


						<div class="col-md-1" >
							<input type="text" class="form-control input-sm text-right" 
								ng-model="disbursementAccount.totalActualTCAmount | number:2" readonly
								name="TC Total" placeholder="0.0">
						</div>

						<div class="col-md-1" >
							<input type="text" class="form-control input-sm text-right"
								ng-model="disbursementAccount.totalActualBCAmount | number:2" readonly
								name="BC Total" placeholder="0.0">
						</div>

						<div class="col-md-1" >
							<input type="text" class="form-control input-sm text-right"
								ng-model="disbursementAccount.totalTCAmount | number:2" readonly
								name="TC Total" placeholder="0.0">
						</div>

						<div class="col-md-1" >
							<input type="text" class="form-control input-sm text-right"
								ng-model="disbursementAccount.totalBCAmount | number:2" readonly
								name="BC Total" placeholder="0.0">
						</div>
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">
									<input type="text" class="form-control input-sm"
										id="remarks{{trIndex}}" name="remarks{{trIndex}}"
										data-ng-model="row.remarks" />
								</div>
							</div>
						</td>
						
					</div>
					
				
					
					<div class="col-md-12">
						<div class="form-group" >
							<label class="col-md-6 control-label bold" >Sub Total </label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="margin-left: 0px;"
									ng-model="disbursementAccount.totalActualTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="margin-left: -25px;"
									ng-model="disbursementAccount.totalActualBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="margin-left: -50px;"
									ng-model="disbursementAccount.totalTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="margin-left: -75px;"
									ng-model="disbursementAccount.totalBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>


						</div>

					</div>


					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1"></th>
								 <th colspan=1  class="width_1 text-center">SI.No</th>
								<th colspan=1 class="width_13 text-center">Operation
									Expense Type</label>
								</th>
								<th colspan=1 class="width_13 text-center">Expense</label></th>
								<th colspan=1  class="width_13 text-center">Company</label></th>
								<th colspan=1 class="width_13 text-center">Account Name</label></th>
								 <th colspan=1  class="width_10 text-center">Sub Account Code</th>
								<th colspan=1  class="width_10 text-center">Short Details</label></th>
								<th colspan=1 class="width_10 text-center">Invoice No.</th>
								<th colspan=1 class="width_10 text-center">Vendor</th>
								<th colspan=1 class="width_8 text-center">Party Name</th>
								<th colspan=1 class=" width_6 text-center">Currency</label></th>
								<th colspan=1 class=" width_6 text-center">Rate</label></th>

								<th colspan=1 class="width_7 text-center">Actual TC Amt</label></th>
								<th colspan=1 class="width_7 text-center">Actual BC Amt </label></th>


								<th colspan=1 class="width_7 text-center">TC Amt</label></th>
								<th colspan=1 class="width_7 text-center">BC Amt
									({{companyCurrency}})</label>
								</th>
								
								<th colspan=1 class="width_7 text-center">Estimated TC Amt</label></th>
								<th colspan=1 class="width_7 text-center">Estimated BC Amt</label></th>
								<th colspan=1 class="width_7 text-center">Remarks</label></th>
								<th colspan=1 class="width_8 text-center"></th>
								 <th  colspan=1 class="width_1"></th>
							</tr>
						</thead>
						<tbody
							ng-repeat="(trIndex, rowOpr) in disbursementAccount.operationtables"
							ng-controller="tableCtrl">
							<tr ng-if="rowOpr.tcAmountOpr > 0">
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="rowOpr.select"><i></i></label></td>  
							  <td><label class="m-b-none" ng-model="row.siNo">{{row.siNo}}</label></td>  
							   <td>
						          <selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
					         </td>

								<td class="width_10 visible-left">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="dtlSeqIdOpr{{trIndex}}" name="dtlSeqIdOpr{{trIndex}}"
												data-ng-model="rowOpr.dtlSeqIdOpr" />
										</div>
									</div>
								</td>

								<td><selectivity list="OperationexpenseTypeList"
										property="rowOpr.expenseTypeOpr"
										id="expenseTypeOpr{{trIndex}}" object="tempDropDownObj"
										ng-model="rowOpr.expenseTypeOpr"
										name="expenseTypeOpr{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + 'Expense Type)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>
								<td><selectivity list="expenseListOpr"
										property="rowOpr.expenseOpr" id="expenseOpr{{trIndex}}"
										object="tempDropDownObj" ng-model="rowOpr.expenseOpr"
										name="expenseOpr{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + 'Expense)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>

								<td><selectivity list="accountList"
										property="rowOpr.accountHeadCodeOpr"
										id="accountHeadCodeOpr{{trIndex}}" object="account"
										ng-model="rowOpr.accountHeadCodeOpr"
										name="accountHeadCodeOpr{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + '(Account Head)'}}"
										form-name="disbursementAccountForm" disabled="true"></selectivity></td>
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="invoiceNoOpr{{trIndex}}" name="invoiceNoOpr{{trIndex}}"
												data-ng-model="rowOpr.invoiceNoOpr" disabled="true"/>
										</div>
									</div>
								</td>
								
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="vendorCodeOpr{{trIndex}}" name="vendorCodeOpr{{trIndex}}"
												data-ng-model="rowOpr.vendorCodeOpr" disabled="true"/>
										</div>
									</div>
								</td>
								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="refIdOpr{{trIndex}}" name="refIdOpr{{trIndex}}"
												data-ng-model="rowOpr.refIdOpr" />
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											{{rowOpr.currencyOpr}}
											    <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" form-name = "disbursementAccountForm"></selectivity>
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">{{rowOpr.exchangeRateOpr}}
											</label>
											  <input type="text" class="form-control input-sm text-right" id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"   ng-keyup="amountCalculationexchange(row.exchangeRate,trIndex,row)"
                      ng-keyup="amountCalculationexchange(row.exchangeRate,trIndex,row)" form-name = "disbursementAccountForm"
                      name="exchangeRate{{trIndex}}" validation="required" friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}">
										</div>
									</div>
								</td>



								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{rowOpr.actualtcAmountOpr}} </label>
											<input type="text" class="form-control input-sm text-right" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                      ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{rowOpr.actualbcAmountOpr}} </label>
											<input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
                      ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
										</div>
									</div>
								</td>


								<td>
									<div class="col-xs-12">
										<label class="col-md-12 control-label text-right ">
											{{rowOpr.tcAmountOpr}} </label>
										<input type="text" class="form-control input-sm text-right" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                      ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
									</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{rowOpr.bcAmountOpr}} </label>
											<input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
                      ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
										</div>
									</div>
								</td>
								
								<td>
									<div class="col-xs-12">
										<label class="col-md-12 control-label text-right ">
											{{rowOpr.estTcAmtOpr}} </label>
										<input type="text" class="form-control input-sm text-right" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                      ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
									</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-12 control-label text-right ">
												{{rowOpr.estBcAmtOpr}} </label>
											<input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
                      ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)" form-name = "disbursementAccountForm"
                      validation="required"  step="0.01" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
										</div>
									</div>
								</td>
								
								<td class="width_5">
								</td>
								<td class="width_5" ng-if="disbursementAccount.supplierCode=='VGLO0006' ||disbursementAccount.supplierCode=='VGLO0004'"  >
								
								<div>
								
								 <a ng-click="printdebitNote(rowOpr.debitNoteNumberopr)"> 
									             <span  style="color: blue;" 
									             tooltip="rowOpr.debitNoteNumberopr" title="DebitNoteNo"
									             class="tool-tip-span font-blue" ng-bind="rowOpr.debitNoteNumberopr"></span> 
									             <i class="fa fa-info-circle text-primary" ng-if="rowOpr.debitNoteNumberopr != null"
																				style="cursor: pointer;" ng-click="printdebitNote(rowOpr.debitNoteNumberopr)"
																				data-toggle="tooltip" data-original-title="{{rowOpr.debitNoteNumberopr}}" tooltip></i>
									         </a> 
								
								 				</div>
								 			
												
 								</td>
							</tr>
							disbursementAccount.indiaPort
							<tr ng-show="disbursementAccount.indiaPort">
								<td><label class="i-checks m-b-none"> <label
										class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-false-value="'N'" ng-true-value="'Y'" name="chkIndTaxOpr"
											id="chkIndTaxOpr" ng-model="rowOpr.chkIndTaxOpr"
											ng-click="chkIndTaxOpr(rowOpr)"> <i></i></label></td>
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
												ng-model="rowOpr.krishiKalyanTaxOpr"
												name="krishiKalyanTaxOpr{{trIndex}}" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(Krishi Kalyan Tax)'}}" />
										</div>
									</div>
								</td>
								<td></td>
								<td></td>
								<td ng-if="isGST">
									<div class="col-sm-12 padding-top-5">
										<label class="col-md-9 control-label">Is Inter-State </label>
										<div class="col-md-3">
											<label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" checked="checked"
												name="isInterStateOpr" ng-model="rowOpr.isInterStateOpr"
												ng-click="chkIndTaxOpr(rowOpr)"
												ng-disabled="rowOpr.statusOpr=='A'"> <i></i></label>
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
								<td></td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label"></label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.sGSTOpr" name="sGST" ng-disabled="true" />
										</div>
									</div>
								</td>
								<td colspan="2" ng-if="isGST && !rowOpr.isInterStateOpr">
									<div class="padding-top-5">
										<label class="col-md-7 control-label">Tax</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm text-right"
												ng-model="rowOpr.cGSTOpr" name="cGSTOpr" ng-disabled="true"
												friendly-name="{{ 'Row' + $index + '(CGST)'}}" />
										</div>
									</div>
								</td>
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
							<label class="col-md-7 control-label bold">Sub Total </label>

							<div class="col-md-1" style="margin-left: 41px">
								<input type="text" class="form-control input-sm text-right"
									style="width: 131px"
									ng-model="disbursementAccount.totalActualTCAmountOpr | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" style="margin-left: 18px">
								<input type="text" class="form-control input-sm text-right"
									style="width: 131px"
									ng-model="disbursementAccount.totalActualBCAmountOpr | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" style="margin-left: 17px">
								<input type="text" class="form-control input-sm text-right"
									style="width: 131px"
									ng-model="disbursementAccount.totalTCAmountOpr | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" style="margin-left: 16px">
								<input type="text" class="form-control input-sm text-right"
									style="width: 131px"
									ng-model="disbursementAccount.totalBCAmountOpr | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>
						</div>

					</div>
					
					<div class="col-md-12">
						<div class="form-group" >
							<label class="col-md-7 control-label bold">Sub Total </label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;margin-left: 10px;"
									ng-model="disbursementAccount.totalActualTCAmountOpr | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 10px;"
									ng-model="disbursementAccount.totalActualBCAmountOpr | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 10px;"
									ng-model="disbursementAccount.totalTCAmountOpr | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 7px;"
									ng-model="disbursementAccount.totalBCAmountOpr | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>
						</div>

					</div>

					<div class="col-md-12">
						<div class="form-group">
							<label class="col-md-7 control-label"><B>GRAND TOTAL</B> </label>

							<div class="col-md-1">
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px;margin-left: 10px;"
									ng-model="disbursementAccount.grandtotalActualTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1">
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 10px;"
									ng-model="disbursementAccount.grandtotalActualBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1">
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 10px;"
									ng-model="disbursementAccount.grandtotalTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1">
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 10px;"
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
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.inBoundLaden}} </label>
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.inBoundLaden40}} </label>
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
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.inBoundEmpty}} </label>
											</div>
										</div>

									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.inBoundEmpty40}} </label>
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
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.outBoundLaden}} </label>
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.outBoundLaden40}} </label>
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
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.outBoundEmpty}} </label>
											</div>
										</div>
									</td>
									<td>
										<div class="row">
											<div class="col-xs-12">
												<label class="col-md-12 control-label text-right ">
													{{disbursementAccount.outBoundEmpty40}} </label>
											</div>
										</div>
									</td>
								</tr>
							</tbody>
						</table>
					</div>
					<div class="padding-right-20">
						 <div class="col-md-4">
                   <button ng-click="addRow(disbursementAccount.credittables)" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
                   <i class="fa fa-plus"></i>
                  </button>
                  <button ng-click="removeRow(disbursementAccount.credittables)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
                   <i class="fa  fa-trash-o"></i>
                  </button>
                </div>
						<div class="col-md-12">
							          <div class="form-group"  ng-if="disbursementAccount.companyCode!='C0001'">
							          <label class="col-md-10 control-label bold">Total
							          </label>
							          <div class="col-md-1">
							           <input type="text" class="form-control input-sm text-right"  ng-model="disbursementAccount.totalTCAmount" readonly
							           name="TC Total" placeholder="0.0">
							          </div>

							          <div class="col-md-1">
							           <input type="text" class="form-control input-sm text-right" ng-model="disbursementAccount.totalBCAmount" readonly
							           name="BC Total" placeholder="0.0">
							          </div>

							         </div>




						</div>
					</div>

				</div> -->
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
					<a id="disAcctExport" stype="display:none"
						href="filePath/DisbursementAccounting.xlsx"
						download="DisbursementAccounting_{{disbursementAccount.disbursemnetCode}}_{{disbursementAccount.voyageNo}}.xlsx"></a>
					<button class="btn btn-success" type="button"
						ng-if="operation=='approve'"
						ng-click="approveDisbursement(disbursementAccountForm)">
						<i class="fa fa-save"></i> Approve
					</button>
					<button class="btn btn-success" id="updatebt" type="button"
								ng-if="isEdit=='true'"
								ng-click="updateuploadfile(disbursementAccountForm,disbursementAccount)">
								<i class="fa fa-save"></i> Update
							</button>
					
					<security:authorize access="hasRole('${form_code}_${export}')">
						<button class="btn btn-primary" ng-click="exportExcel()">
							Export Excel</button>
					</security:authorize>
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
