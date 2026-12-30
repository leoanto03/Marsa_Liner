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
			<form class="form-horizontal" name="agencyJobForm"
				novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group" ng-if="isEdit=='true'" ng-hide="true">
								<label class="col-md-4 control-label"> Job Code
									<span style="color: red;">*</span>
								</label> <label class="col-md-1 control-label">{{agencyJob.disbursemnetCode}}</label>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">Company <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="companyList"
										ng-model="agencyJob.companyCode"
										property="agencyJob.companyCode" id="companyCode"
										name="companyCode" validation="required"
										friendly-name="Company" form-name="agencyJobForm"></selectivity>
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-4 control-label">Job Type </label>
								<div class="col-md-5">
									<selectivity list="jobTypeList"
										ng-model="agencyJob.jobType"
										property="agencyJob.jobType" id="jobType"
										name="jobType" validation="required"
										friendly-name="Job Type" form-name="agencyJobForm"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">Job Date
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-5 control-label">
									<ng-bs3-datepicker
										data-ng-model="agencyJob.disdisbursemnetDate"
										date-format="DD/MM/YYYY" form-name="agencyJobForm"
										friendly-name="Date" form-name="agencyJobForm"
										data-ng-change="enableTaxComponent();"
										id="disdisbursemnetDate" />
								</div>
							</div>
							<div class="form-group">
        						<label class="col-md-4 control-label">Job Duration
         							<span style="color: red;">*</span>
        						</label>
        						<div class="col-md-5">
                                 <input type="text" placeholder="Job Duration"
										ng-model="agencyJob.jobDuration" name="jobDuration"
										class="form-control input-sm">
	         					       						
        						</div>
       						</div>
       						
       						
							<div class="form-group">
								<label class="col-md-4 control-label">Vendor Type<span
									style="color: red;"></span>
								</label>
								<div class="col-md-5">
                                          
									<selectivity list="vendorTypeList"
										property="agencyJob.supplierType"
										ng-model="agencyJob.supplierType" id="supplierType"
										name="supplierType" object="tempDropDownObj"
										validation="" friendly-name="supplierType"
										form-name="agencyJobForm"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">Vendor <span
									style="color: red;"></span>
								</label>
								<div class="col-md-5">
                                          
									<selectivity list="supplierList"
										property="agencyJob.supplierCode"
										ng-model="agencyJob.supplierCode" id="supplierCode"
										name="supplierCode" object="tempDropDownObj"
										validation="" friendly-name="Supplier"
										form-name="agencyJobForm"></selectivity>
								</div>
							</div> 
							
							<div class="form-group">
								<label class="col-md-4 control-label">Customer <span
									style="color: red;"></span>
								</label>
								<div class="col-md-5">
                                          
									<selectivity list="customerhdrList"
											property="agencyJob.customerName" id="customer"
											name="customer" ng-model="agencyJob.customerName"
											validation="" friendly-name="Customer"
											form-name="agencyJobForm"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">PO reference No </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="poRefNum"
										ng-model="agencyJob.poRefNum" id="poRefNum">
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">Payer <span
									style="color: red;"></span>
								</label>
								<div class="col-md-5">
                                          
									<ui-select ng-model="agencyJob.payerName"
											ng-disabled="disabled" appendToBody="true"> <ui-select-match
											placeholder="Select a payer...">{{$select.selected.text}}</ui-select-match>
										<ui-select-choices
											repeat="mlo.id as mlo in mloList | propsFilter: {id: $select.search,text: $select.search, payerShortName: $select.search,Pol: $select.search,Pod: $select.search,payerAddress:$select.search} | limitTo: display_limit"
											buffered-scroll="increaseLimit();">
										<div class="col-md-12 col-sm-12 col-lg-12 pt-lr-0">
											<div class="col-md-4 pull-left pt-lr-1"
												ng-bind-html="mlo.payerShortName | highlight: $select.search"></div>
											<div class="col-md-4 pull-left pt-lr-1"
												ng-bind-html="mlo.text | highlight: $select.search"></div>
											<div class="col-md-2 pull-left pt-lr-1"
												ng-bind-html="mlo.Pol | highlight: $select.search"></div>
											<div class="col-md-2 pull-left pt-lr-1"
												ng-bind-html="mlo.Pod | highlight: $select.search"></div>
											<div class="col-md-4  pull-left pt-lr-1"
												ng-bind-html="mlo.payerAddress | highlight: $select.search"></div>
										</div>
										</ui-select-choices>
										<div></div>
										</ui-select>
								</div>
							</div>
								<!-- <div class="col-md-5">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control"
											ng-model="agencyJob.disdisbursemnetDate"
											placeholder="dd/mm/yyyy" id="disdisbursemnetDate"
											name="disdisbursemnetDate" onchange="checkDate();"
											value="{{agencyJob.disdisbursemnetDate}}"
											friendly-name="Date" form-name="agencyJobForm" />
										<span class="input-group-addon"> <span
											class="glyphicon glyphicon-calendar"> </span>
										</span>
									</div>
								</div> -->
							<!-- <div class="form-group">
								<label class="col-md-4 control-label">Vessel <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="vesselList"
										property="agencyJob.vesselCode"
										ng-model="agencyJob.vesselCode" id="vesselCode"
										name="vesselCode" object="tempDropDownObj"
										validation="required" friendly-name="Vessel"
										form-name="agencyJobForm"></selectivity>
									  <select ng-model="agencyJob.vesselCode"
                                   id="vessel_id"
                                   name="berthId"
                                   allow-single-deselect="true"
                                   chosen
                                   search_contains="true"     ng-change="getVoyage1(r)"                              
                                   ng-options="r as r.text for r in vesselList" style="width: 200px;">
                                   </select>
								</div>
							</div> -->


							<!-- <div class="form-group">
								<label for="inputPassword" class="control-label col-md-4">
									Slot A/C <span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									                 <input type="text" placeholder="Search Slot A/C" ng-model="agencyJob.slotAccCode" name="slotAccCode"
                                                        typeahead="c  as c.vesselName for c in vesselList | filter:$viewValue | limitTo:10"  typeahead-on-select='getVoyage($item, $model, $label)'
                                                        class="form-control input-sm" required >
									<selectivity list="slotAccList"
										property="agencyJob.slotAccCode"
										ng-model="agencyJob.slotAccCode" id="slotAccCode"
										name="slotAccCode" validation="required"
										friendly-name="Slot A/C" form-name="agencyJobForm"></selectivity>
								</div>
							</div> -->

							
							<!-- <div class="form-group">
	        					 <label class="col-md-4 control-label">Party Invoice No.
	         					 	 <span style="color: red;">*</span>
                                 </label>
	                             <div class="col-md-5">
		                             <input type="text" class="form-control input-sm" name="partyInvoiceNo"  ng-model="agencyJob.partyInvoiceNo"  
		                             validation="required" friendly-name="Party Invoice No." form-name="agencyJobForm" id="partyInvoiceNo">
	                             </div>
                            </div>  
                            <div class="form-group">
                              <label class="col-md-4 control-label">Purchase No.
                                
                                 </label>
                              <div class="col-md-5">
                               <input type="text" class="form-control input-sm" name="purchaseNo"  ng-model="agencyJob.purchaseNo"  
                               id="purchaseNo">
                              </div>
                            </div>   -->

							
							<!-- <div class="form-group">
                              <label class="col-md-4 control-label">Description
                                 
                                 </label>
                              <div class="col-md-5">
                               <textarea ng-model="agencyJob.description" name="description" class="custom-scroll width_100" rows="2" 
                                     id="description"></textarea>
                              </div>
                            </div> -->
							<!--<div class="form-group">
								<label class="col-md-4 control-label">Arrival Date </label>
								<div class="col-md-5">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control"
											ng-model="agencyJob.arrivalDate"
											placeholder="dd/mm/yyyy" id="arrivalDate" name="arrivalDate"
											value="{{agencyJob.arrivalDate}}"
											friendly-name="Arrival Date"
											form-name="agencyJobForm" /> <span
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
										ng-model="agencyJob.grt" id="grt">
								</div>
							</div> -->
							
							<div class="form-group" ng-if="isEdit!='true'">
								<label class="col-md-4 control-label">File Upload <span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<div class="input-group">


										<input type="file" class="form-control input-sm"
											validation="required" friendly-name="File Upload"
											name="excelfile" ng-model="excelfile"
											form-name="agencyJobForm"
											onchange="angular.element(this).scope().uploadFile(this)" />
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File">
												Add File
												<i class="fa fa-plus"></i>
											</button>
										</span>
									</div>

									<div class=""
										ng-repeat="(tIndex, filelist) in agencyJob.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{agencyJob.disbursemnetCode}}/{{filelist.filename}}"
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
											ng-model="excelfile" form-name="agencyJobForm"
											onchange="angular.element(this).scope().uploadFile(this)" />
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File">
												Add File
												<i class="fa fa-plus"></i>
											</button>
										</span>
									</div>

									<div class=""
										ng-repeat="(tIndex, filelist) in agencyJob.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{agencyJob.disbursemnetCode}}/{{filelist.filename}}"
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
								<label class="col-md-4 control-label">Vessel <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="vesselList"
										property="agencyJob.vesselCode"
										ng-model="agencyJob.vesselCode" id="vesselCode"
										name="vesselCode" object="tempDropDownObj"
										validation="required" friendly-name="Vessel"
										form-name="agencyJobForm"></selectivity>
									<!--   <select ng-model="agencyJob.vesselCode"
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
								<label class="col-md-4 control-label">Rotation No <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" placeholder="Rotation No"
										ng-model="agencyJob.rotationNo" name="rotationNo"
										class="form-control input-sm">
									<!-- <selectivity list="sectorList"
										property="agencyJob.sectorCode"
										ng-model="agencyJob.sectorCode" id="sectorCode"
										name="sectorCode" object="tempDropDownObj" validation="required"
										friendly-name="sectorCode" form-name="agencyJobForm"></selectivity> -->
								</div>
							</div>
							
							<!-- <div class="form-group">
                               <label class="col-md-4 control-label">Type</label>
                               <div class="col-md-5">
                                 <div class="radio radio-inline">
                                   <label class="i-checks">
                                       <input type="radio" class="radiobox style-0" ng_model="agencyJob.disbursementMode" value="P" name="disbursementMode" checked="checked"   >
                                        <i></i>
                                     Proforma
                                   </label>
                                  </div>
                                  <div class="radio  radio-inline">
                                   <label class="i-checks">
                                     <input type="radio" class="radiobox style-0" ng_model="agencyJob.disbursementMode" value="F" name="voyageType" >
                                     <i></i>
                                      Final 
                                   </label>
                                 </div>
                               </div>
                              </div>  -->
							<!-- <div class="form-group">
								<label class="col-md-4 control-label">Last Submitted MSA
								</label>
								<div class="col-md-3" style="margin-top: 7px;">
									{{agencyJob.monthOfYear}}</div>

							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Month/Year <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-3">
									<selectivity list="monthList"
										property="agencyJob.month"
										ng-model="agencyJob.month" id="month" name="month"
										validation="required" friendly-name="Month"
										form-name="agencyJobForm"></selectivity>
								</div>
								<div class="col-md-2">
									<selectivity list="yearList"
										property="agencyJob.year"
										ng-model="agencyJob.year" id="year" name="year"
										validation="required" friendly-name="year"
										form-name="agencyJobForm"></selectivity>
								</div>
								<i class="fa fa-info-circle  text" data-ng-click="mda(agencyJob.supplierCode)"></i>
							</div> -->


							<div class="form-group">
								<label class="col-md-4 control-label">Voyage <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<!-- <input type="text" placeholder="Search Voyage" ng-model="agencyJob.voyageNo" name="voyageNo" 
                                          typeahead="c  as c.voyageNo for c in voyageList | filter:$viewValue | limitTo:10"  typeahead-on-select='getPort($item, $model, $label)'
                                          class="form-control input-sm" required >   -->
									<selectivity list="voyageList"
										property="agencyJob.voyageNo"
										ng-model="agencyJob.voyageNo" id="voyageNo"
										name="voyageNo" validation="required" friendly-name="Voyage"
										form-name="agencyJobForm"></selectivity>
								</div>
								<!-- <div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" >
		                             <i class="fa fa-refresh text-primary" style="color:red"
									style="cursor: pointer;"  ng-click="refreshPortCost()"
									data-toggle="tooltip" data-original-title="Port Cost Refresh" tooltip></i>
	                             </div> -->
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Port/Terminal <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<!--                               <input type="text" placeholder="Search Port" ng-model="agencyJob.portCode" name="portCode"
                                                        typeahead="c  as c.portCode for c in portList | filter:$viewValue | limitTo:10"  
                                                        class="form-control input-sm" required > -->
									<selectivity list="portList" 
										property="agencyJob.portCode"
										ng-model="agencyJob.portCode" id="portCode"
										name="portCode" object="tempDropDownObj" validation="required"
										friendly-name="Port" form-name="agencyJobForm"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">Scope of Work </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="workScope"
										ng-model="agencyJob.workScope" id="workScope">
								</div>
							</div>
							
 							<div class="form-group">
								<label class="col-md-4 control-label">Currency </label>
								<div class="col-md-5">
									<!-- <label class="col-md-1 control-label">{{agencyJob.currencyCode}}</label> -->
									<selectivity  list="currencyList" property="agencyJob.currencyCode" ng-model="agencyJob.currencyCode" 
									id="currencyCode"  name="currencyCode" object="tempDropDownObj" validation="" friendly-name="Currency" form-name="agencyJobForm"></selectivity>
								</div>
							</div>
							  
							 <div class="form-group">
								<label class="col-md-4 control-label">Exchange Rate <span
									style="color: red;"></span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm text-right"
										name="exchangeRate"
										ng-change="changedExrate(agencyJob.exchangeRate)"
										ng-model="agencyJob.exchangeRate"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
										validation="" friendly-name="Exchange Rate"
										form-name="agencyJobForm" id="exchangeRate"
										ng-keyup="exchageratehdr(agencyJob.exchangeRate)"
										ng-blur="exchageratehdrVal(agencyJob.exchangeRate)">
								</div>
							</div> 
							
							<div class="form-group">
								<label class="col-md-4 control-label">Job Status </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="status"
										ng-model="agencyJob.status" id="status" disabled =disabled>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> ETA </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="eta"
										ng-model="agencyJob.eta" id="eta" disabled =disabled>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> ETD </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="etd"
										ng-model="agencyJob.etd" id="etd" disabled =disabled>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Requested By</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="requestBy"
										ng-model="agencyJob.requestBy" id="requestBy" disabled =disabled>
								</div>
							</div>
							
                           <!--  <div class="form-group">
                             <label class="col-md-4 control-label">Due Date
                              
                             </label>
                             <div class="col-md-5">
                             <div class='input-group date datetimepick'>
                                 <input type="text" class="form-control" ng-model="agencyJob.dueDate" placeholder="dd/mm/yyyy" id="dueDate"
                                   value="{{agencyJob.dueDate}}" /> <span class="input-group-addon"> <span
                                   class="glyphicon glyphicon-calendar"> </span>
                                  </span>
                                </div>
                             </div>
                            </div> -->

							<!-- <div class="form-group">
                             <label class="col-md-4 control-label">Amount TC
                               
                             </label>
                             <div class="col-md-5">
                               <input type="text" class="form-control input-sm" name="amountLocal"  ng-model="agencyJob.amountLocal" 
                               validator="required" valid-method="submit" message-id="amountLocal" id="amountLocal">    
                               
                                <input type="text" class="form-control input-sm text-right" ng-model="agencyJob.amountLocal" readonly="readonly"
                               name="amountLocal" ng-keyup="amountLocalCalculation(agencyJob.amountLocal)" form-name="agencyJobForm" 
                               validation="numeric|required" ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" friendly-name="Amount TC" >            
                             </div>
                            </div> -->
							<!--  <div class="form-group">
                             <label class="col-md-4 control-label">Amount BC
                               
                             </label>
                             <div class="col-md-5">
                               <input type="text" class="form-control input-sm" name="amountUsd"  ng-model="agencyJob.amountUsd" 
                               validator="required" valid-method="submit" message-id="amountUsd" id="amountUsd">
                               
                                 <input type="text" class="form-control input-sm text-right" ng-model="agencyJob.amountUsd" readonly="readonly"
                               name="amountUsd" ng-keyup="amountCalculation(agencyJob.amountUsd)" form-name="agencyJobForm" 
                               validation="numeric|required" ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" friendly-name="Amount BC" >                
                             </div>
                            </div> -->
							<!--<div class="form-group">
								<label class="col-md-4 control-label">Sailed Date </label>
								<div class="col-md-5">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control"
											ng-model="agencyJob.sailedDate"
											placeholder="dd/mm/yyyy" id="sailedDate"
											value="{{agencyJob.sailedDate}}" /> <span
											class="input-group-addon"> <span
											class="glyphicon glyphicon-calendar"> </span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">NRT </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="nrt"
										ng-model="agencyJob.nrt" id="nrt">
								</div>
							</div> -->
						</fieldset>
					</div>
				</div>
				<div class="table-responsive clear">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1"><label
									class="i-checks m-b-none"> <input type="checkbox"
										name="post[]" ng-model="selectall"
										ng-click="selectAll(selectall)"> <i></i>
								</label></th>
								<!-- <th colspan=1  class="width_1 text-center">SI.No</th> -->
								<th colspan=1 class="width_13 text-center">Job Type<span
									style="color: red;">*</span></label></th>
									
								<th colspan=1 class="width_13 text-center">Job Name<span
									style="color: red;">*</span></label></th>

								<th colspan=1 class="width_8 text-center">Remarks<span
									></span></label></th>
									
								<th colspan=1 class="width_8 text-center">Actual Cost<span
									style="color: red;">*</span></th>
								<th colspan=1 class="width_8 text-center">Fee<span
									style="color: red;">*</span></th>

							</tr>
						</thead>
						<tbody
							ng-repeat="(trIndex, row) in agencyJob.credittables"
							ng-controller="tableCtrl">
							<tr>

								<td class=""><label class="i-checks m-b-none"><input
										type="checkbox" name="post[]" ng-model="row.select"
										ng-disabled="row.rowDisabled" ng-click="selectone(row.select)" 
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


								<td><selectivity list="jobTypeList"
										property="row.jobType" id="jobType{{trIndex}}"
										object="tempDropDownObj"
										disabled="row.isDisabled || row.status=='A'">
									ng-model="row.jobType" name ="jobType{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Job Type)'}}" form-name = "agencyJobForm"></selectivity></td>
									
								<td><selectivity list="jobList"
										property="row.jobName" id="jobName{{trIndex}}"
										object="tempDropDownObj"
										disabled="row.isDisabled || row.status=='A'">
									ng-model="row.jobName" name ="jobName{{trIndex}}"
									validation="required" friendly-name="{{ 'Row' + $index +
									'Job Name)'}}" form-name = "agencyJobForm"></selectivity></td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength="200" id="remarks{{trIndex}}"
												name="remarks{{trIndex}}" data-ng-model="row.remarks"/>
										</div>
									</div>
								</td>


								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="actualCost{{trIndex}}" ng-model="row.actualCost"
												name="actualCost{{trIndex}}"
												ng-blur="totalCalculationCost(agencyJob.credittables)"
												form-name="agencyJobForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Actual Cost)'}}"
												>
												
										</div>
									</div>
								</td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												id="feeAmount{{trIndex}}" ng-model="row.feeAmount"
												name="feeAmount{{trIndex}}"
												ng-blur="totalCalculationFee(agencyJob.credittables)"
												form-name="agencyJobForm"
												ng-pattern-restrict="^\d+(?:\.\d{0,6})?$"
												validation="" step="0.01"
												friendly-name="{{ 'Row' + $index + '(Fee Amount)'}}">
										</div>
									</div>
								</td>
								
							</tr>

						</tbody>
					</table>
					
 					<div class="table-responsive"> 
 						<div class="padding-right-5"> 
 							<div class="col-md-4" > 
 								  <button ng-click="addRow(agencyJob.credittables)" 
 									class="btn btn-sm btn-info" tooltip="Add Row" type="button"> 
 									<i class="fa fa-plus"></i> 
 								</button> 
 								<button ng-click="removeRow(agencyJob.credittables)" 
 									class="btn btn-sm btn-danger" type="button" tooltip="Delete"> 
 									<i class="fa  fa-trash-o"></i> 
 								</button>   
 							</div> 
 							<div class="col-md-8" > 
 								<div class="form-group"> 
 									<label class="col-md-6 control-label">Total </label> 
 									<div class="col-md-3"> 
 										<input type="text" class="form-control input-sm text-right" 
 											ng-model="agencyJob.totalCostAmount" readonly 
 											name="Cost Total" placeholder="0.0"> 
 									</div> 
 									<div class="col-md-3"> 
 										<input type="text" class="form-control input-sm text-right" 
 											ng-model="agencyJob.totalFeeAmount" readonly 
 											name="Fee Total" placeholder="0.0"> 
 									</div> 
 								</div> 
 							</div> 
 						</div> 
 					</div> 

				</div>

				<br>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" id="savebt" ng-model="savebt"
								type="button"
								ng-click="submit(agencyJobForm,agencyJob)"
								ng-if="isEdit!='true'">
								<i class="fa fa-plus"></i> Save
							</button>

							<button class="btn btn-success" id="final" ng-model="final"
								type="button"
								ng-click="submitFinal(agencyJobForm,agencyJob)">
								Submit</button>


							<button class="btn btn-info" type="button" ng-if="isEdit!='true'"
								ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-success" id="updatebt" type="button"
								ng-if="isEdit=='true'"
								ng-click="submit(agencyJobForm,agencyJob)">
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

<script type="text/ng-template" id="greatThenpop">	
		
<div>
<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-body" style="font-size: 17px;font-weight: bold;">
   <div  style="text-align: center;">Do you want to proceed late request?</div>
   <div class="model-footer" style="text-align: center;border-top: -1px solid #e5e5e5;padding: 6px;">
    <div class="row">
     <div class="col-md-12">
      <button style="width: 10em;height: 38px;margin-top: 40px;margin-inline-start: -23px;margin-right: 175px; class="btn btn-success" type="Request" class="btn btn-success" data-ng-click="normalSave()" >
       <i class="fa fa-check"></i>
      Yes
      </button>
      <button class="btn btn-danger" style="width: 10em;height: 38px;margin-top: 40px;margin-inline-start: 0px;margin-right: -48px;type="reset" class="btn btn-success"  data-ng-click="closeUpload()">
       <i class="fa fa-close"></i>
       No
      </button>
     </div>
    </div>
   </div>
  </div>
 </div>
</div>
</div>
		
	</script>
	
	
	
	<script type="text/ng-template" id="lessThenPop">	
		
<div>
<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-body" style="font-size: 17px;font-weight: bold;">
   <div  style="text-align: center;">Do you want to proceed early request??</div>
   <div class="model-footer" style="text-align: center;border-top: -1px solid #e5e5e5;padding: 6px;">
    <div class="row">
     <div class="col-md-12">
      <button style="width: 10em;height: 38px;margin-top: 40px;margin-inline-start: -23px;margin-right: 175px; class="btn btn-success" type="Request" class="btn btn-success" data-ng-click="normalSave()" >
       <i class="fa fa-check"></i>
      Yes
      </button>
      <button class="btn btn-danger" style="width: 10em;height: 38px;margin-top: 40px;margin-inline-start: 60px;margin-right: -15px;type="reset" class="btn btn-success"  data-ng-click="closeUpload()">
       <i class="fa fa-close"></i>
       No
      </button>
     </div>
    </div>
   </div>
  </div>
 </div>
</div>
</div>
		
	</script>