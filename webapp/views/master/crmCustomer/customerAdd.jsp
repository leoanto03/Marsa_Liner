<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
.tooltip {
  position: relative;
  display: inline-block;
  border-bottom: 1px dotted black;
}

.tooltip .tooltiptext {
  visibility: hidden;
  width: 120px;
  background-color: #555;
  color: #fff;
  text-align: center;
  border-radius: 6px;
  padding: 5px 0;
  position: absolute;
  z-index: 1;
  bottom: 125%;
  left: 50%;
  margin-left: -60px;
  opacity: 0;
  transition: opacity 0.3s;
}

.tooltip .tooltiptext::after {
  content: "";
  position: absolute;
  top: 100%;
  left: 50%;
  margin-left: -5px;
  border-width: 5px;
  border-style: solid;
  border-color: #555 transparent transparent transparent;
}

.tooltip:hover .tooltiptext {
  visibility: visible;
  opacity: 1;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>CRM</a>
    </li>
    <li>
     <a x-ui-sref="app.operations.voyage">customer</a>
    </li>
    <li>
     <a x-ui-sref="app.operations.voyage.scheduleVoyage-add">Add</a>
    </li>
   </ol>
  </div>
		<div class="panel-body">
			<form class="form-horizontal" method="POST" name="CustomerMasterForm"
				novalidate>
				<div class="row">
											  <legend style="color: red"><b style="
    margin-left: 111px;
    padding-left: 14%;
">  All fields are mandatory. If any field is not applicable for your location, please use 'N.A.' </b></legend>
<fieldset>
 <legend style="background:#808080 ;"><b>Customer Details:</b></legend>
				
					<div class="col-sm-12 col-md-12 col-lg-6">
						
							<div class="form-group" ng-if="isEdit">
								<label class="col-md-4 control-label"> Customer ID <span
									style="color: red;"></span>
								</label>
								<div class="col-md-5">
									<label class="col-md-6 control-label" ng-if="isEdit">{{customer.custCode}}</label>
								</div>
							</div>
							
							
									<div class="form-group">
								<label class="control-label col-md-4">Country<span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="countryList" property="customer.countryname"
										id="countryname" ng-model="customer.countryname" data-toggle="tooltip" title="Please Enter Country"
										   name="countryname"	validation="required"
										friendly-name="Country" form-name="CustomerMasterForm" ></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Territory Code<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
								
								<selectivity list="territoryList" 
										ng-model="customer.territoryCode"
										property="customer.territoryCode" id="territoryCode"  
										data-toggle="tooltip" title="Please Enter Territory Code"
										object="territoryCode" name="territoryCode"
										friendly-name="Territory Code" validation="required"
										form-name="CustomerMasterForm">
								</selectivity>
								</div>
						
								
							</div>
								<div class="form-group">
								<label class="col-md-4 control-label">Sales Person
								</label>
								<div class="col-md-7">
								<label class="col-md-6 control-label" style="text-align: left;">{{customer.sales}}</label>
								</div>
								</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Nature of Business of Customer<span style="color: red;">*</span></label>
								<div class="col-md-5">
									<selectivity list="categoryList"
										ng-model="customer.category"
										property="customer.category" id="category" data-toggle="tooltip"
										 title="Please Enter Category of Applicant"
										object="category" name="category"
										friendly-name="Category of Applicant" validation="required"
										form-name="CustomerMasterForm" ></selectivity>
										</div>
										</div>
										
										<div class="form-group" ng-if="customer.category=='Others'">
												<label class="col-md-4 control-label"> <span style="color: red;">*</span></label>
										<div class="col-md-5" >
											<input type="text"  placeholder="Please Enter Category Here"
										id="category" name="category1" class="form-control input-sm"
										ng-model="customer.category1"
										property="customer.category1" data-toggle="tooltip" title="Please Enter Name of Organisation"
										validation="required" friendly-name="Others-Category Of Applicant"
										form-name="CustomerMasterForm" 
										 />
										</div>
							
								
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Name of the Organisation <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5 ">
								
									<input type="text" class="form-control input-sm text-uppercase"
										id="custname" name="custname"
										ng-model="customer.custname" data-toggle="tooltip" title="Please Enter Name of Organisation"
										validation="required" friendly-name="Name of Organisation"
										form-name="CustomerMasterForm"
										ng-pattern-restrict="^\d+(?:\.\d{0,0})?$"
										validation="required"  />
										
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Customer
									Short Name <span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm text-uppercase"
										name="custshortname" ng-model="customer.custshortname"
										message-id="custshortname" id="txtCustomerShortName"  data-toggle="tooltip" title="Please Enter Customer Short Name"
										validation="required" friendly-name="Customer Short Name"
										form-name="CustomerMasterForm" maxlength="6"										
										typeahead="r.id as r.id for r in customerShortNameList| filter:$viewValue |limitTo:10 | concatCustomerShortName:$viewValue"
										typeahead-min-length='1' />
								</div>
								
							</div>
							
							<div class="form-group" ng-if="customer.compcons=='Others'">
								<label class="col-md-4 control-label">
								<span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
								
									<input type="text" class="form-control input-sm" placeholder="Please Enter Company Constitution Here"
										ng-disabled="disabled" name="compcons1"  data-toggle="tooltip" title="Please Enter Company Constitution"
										ng-model="customer.compcons1" id="compcons1"  validation="required" 
										friendly-name="Others-Company Constitution "
										form-name="CustomerMasterForm" >
									
								</div>
						
								
							</div>
								<!-- <div class="form-group">
								<label class="col-md-4 control-label">Date of Founding
								</label>
									<div class="col-md-5">
										<ng-bs3-datepicker data-ng-model="customer.fromDate" id="fromDate"
										name="fromDate"/>
										
										</div>
							</div> -->
							<div class="form-group">
								<label class="col-md-4 control-label">Company Regn./TL/CIN/UEN/NIB No.<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
											<input type="text" class="form-control input-sm"
										ng-disabled="disabled" name="codeNo"  data-toggle="tooltip" title="Please Enter TL/CIN/UEN/NIB No"
										ng-model="customer.codeNo" id="codeNo"  validation="required"
										friendly-name="Company Regn./TL/CIN/UEN/NIB No."
										form-name="CustomerMasterForm"  />
								</div>
							</div>
							
							
							<div class="form-group" ng-if="customer.countryname=='AE'">
								<label class="col-md-4 control-label">Company Regn./TL/CIN/UEN/NIB Date<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
								<ng-bs3-datepicker data-ng-model="customer.companyRegDate" id="companyRegDate"
								friendly-name="Trade Licence validity"  name="companyRegDate" validation="required" 
								form-name="CustomerMasterForm" />
								
								</div>
							</div>
							
							
							<div class="form-group" ng-if="customer.countryname=='ARE'">
								<label class="col-md-4 control-label">Trade License Validity<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5" ng-if="customer.countryname=='ARE'">
											<input type="text" placeholder="Please Enter Trade License Validity  Here" class="form-control input-sm"
										ng-disabled="disabled" name="trade"  data-toggle="tooltip" title="Please Enter Trade License Validity"
										ng-model="customer.trade" id="trade" >
								</div>
							</div>
							<div class="form-group" ng-if="customer.countryname=='IND'">
								<label class="col-md-4 control-label">Company Tax Registration No./PAN No.<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5"  ng-if="customer.countryname=='IND'">
								
										<input type="text"  placeholder="Please Enter Company Tax Registration No Here"
										id="regNo" name="regNo" class="form-control input-sm"
										ng-model="customer.regNo"
										property="customer.regNo" data-toggle="tooltip" title="Please Enter Company Tax Registration No"
										validation="required" friendly-name="Company Tax Registration No"
										form-name="CustomerMasterForm"
										 />
								</div>
								
								<div class="col-md-5"  ng-if="customer.countryname!='IND'">
								
								<input type="text" class="form-control input-sm"
										ng-disabled="disabled" name="regNo"   data-toggle="tooltip" 
										title="Please Enter Company Tax Registration No"
										ng-model="customer.regNo" id="regNo" >
								</div>
							</div>
							
								<div class="form-group" ng-if="customer.nongst==false;customer.countryname!='AE'">
								<label class="col-md-4 control-label" ng-if="customer.nongst==false">Transaction Tax/GSTNo.<span
									style="color: red;">*</span> 
								</label>
								<div class="col-md-5" ng-if="customer.countryname=='IND'">
								
								<input type="text"  placeholder="Please Enter GSTNo Here"
										id="taxNo" name="taxNo" class="form-control input-sm"
										ng-model="customer.taxNo"
										property="customer.taxNo" data-toggle="tooltip" title="Please Enter GST No"
										validation="required" friendly-name="Company Transaction Tax No  (GST etc.,)"
										form-name="CustomerMasterForm" onkeypress="return /[a-zA-Z0-9]/i.test(event.key)"
										
										 />
									
								</div>
							
							
								
								<div class="col-md-5"  ng-if="customer.countryname!='IND'">
										<input type="text" class="form-control input-sm"
										ng-disabled="disabled" name="taxNo"  
										data-toggle="tooltip" title="Please Enter Company Transaction Tax No  (GST etc.,)"
										ng-model="customer.taxNo" id="taxNo"	
										validation="required" friendly-name="Company Transaction Tax No  (GST etc.,)"
										form-name="CustomerMasterForm" >
								</div>
							</div>
							
							<div class="form-group" ng-if="customer.nongst==true">
								<label class="col-md-4 control-label" ng-if="customer.nongst==true">Transaction Tax/GSTNo
								</label>
								<div class="col-md-5" ng-if="customer.countryname=='IND'">
								
								<input type="text"  placeholder="Please Enter GSTNo Here"
										id="taxNo" name="taxNo" class="form-control input-sm"
										ng-model="customer.taxNo"
										property="customer.taxNo" data-toggle="tooltip" title="Please Enter GST No"
									
										form-name="CustomerMasterForm"
										 />
									
								</div>
							
							
								
								<div class="col-md-5"  ng-if="customer.countryname!='IND'">
										<input type="text" class="form-control input-sm"
										ng-disabled="disabled" name="taxNo"  
										data-toggle="tooltip" title="Please Enter Company Transaction Tax No  (GST etc.,)"
										ng-model="customer.taxNo" id="taxNo"	
										
										form-name="CustomerMasterForm" >
								</div>
							</div>
							
							
								<div class="form-group"  ng-if="customer.countryname=='IND'">
								<label class="col-md-4 control-label"> GST Document
												</label>
												<div class="col-md-5">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"
															class="form-control input-sm" friendly-name="File Upload"
															name="excelfile" ng-model="excelfile"
															
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfiles3()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div style="padding-left: 53%;" ng-repeat="(tIndex, filelist) in customer.files3">
							<a id="tbnewExport{{tIndex}}" style="display: none"
								href="filePath/{{customer.custCode}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a>
							<div ng-if="filelist.custCode!=''">
								{{tIndex+1}} ) <a ng-click="downloadNewFile3(tIndex)"
									style="color: green">{{filelist.filename}}</a>
							</div>

							<div ng-if="filelist.custCode==''">
								{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
								<button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfiles4(filelist.filename)"
									data-toggle="tooltip" title="Delete file">
									<i class="fa fa-trash"></i>
								</button>
							</div>

						</div>
						
								<div class="form-group"  ng-if="customer.countryname=='IND'">
								<label class="col-md-4 control-label">TAN No<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5" ng-if="customer.countryname=='IND'">
								
								<input type="text"  placeholder="Please Enter Tan No Here"
										id="tan" name="tan" class="form-control input-sm"
										ng-model="customer.tan"
										property="customer.tan" data-toggle="tooltip" title="Please Enter TAN"
										validation="required" friendly-name="Tan No"
										form-name="CustomerMasterForm"
										 />
									
								</div>
							
							</div>
						 <div class="form-group">
								<label class="col-md-4 control-label"> VAT/TAN Number.<span
									style="color: red;">*</span> </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="vatno"   
									data-toggle="tooltip" title="Please Enter VAT Reg. No."
										id="vatno" ng-model="customer.vatno" maxlength="20"
											validation="required" friendly-name="Vat No"
										form-name="CustomerMasterForm"/>
								</div>
							</div> 
							
							
							<!-- <div class="form-group" ng-if="customer.countryname!='IN';customer.countryname!='AE'">
								<label class="col-md-4 control-label"> PAN Number</label>
								<div class="col-md-5" ng-if="customer.countryname!='IN'">
									<input type="text" class="form-control input-sm" name="vatno"   
									data-toggle="tooltip" title="Please Enter PAN. No."
										id="panNo" ng-model="customer.panNo" maxlength="50"
											friendly-name="PAN No"
										form-name="CustomerMasterForm"/>
								</div>
							</div>  -->
							
							<div class="form-group" ng-if="customer.countryname=='IN'">
								<label class="col-md-4 control-label" ng-if="customer.countryname=='IN'"> PAN Number<span
									style="color: red;">*</span></label>
								<div class="col-md-5" ng-if="customer.countryname=='IN'">
									<input type="text" class="form-control input-sm" name="vatno"   
									data-toggle="tooltip" title="Please Enter PAN. No."
										id="panNo" ng-model="customer.panNo" maxlength="50"
										validation="required" 	friendly-name="PAN No"
										form-name="CustomerMasterForm"/>
								</div>
							</div> 
								
                       <div class="form-group"  ng-if="customer.countryname=='IND'">
								<label class="col-md-4 control-label">IE Code<span
									style="color: red;">*</span>
								
								</label>
								<div class="col-md-5">
								
										
										<input type="text"  placeholder="Please Enter IE Code Here"
										id="iecode" name="iecode" class="form-control input-sm"
										ng-model="customer.iecode"
										property="customer.iecode" data-toggle="tooltip" title="Please Enter IE Code"
										 
										 />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Cargo Type <span
									style="color: red;">*</span></label>
								<div class="col-md-7">
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" name="booking" ng-model="customer.gencargo"
										ng-disabled="disabled"> <i></i> General Cargo
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" name="pricing" ng-model="customer.refercargo"
										ng-disabled="disabled"> <i></i> Reefer Cargo
									</label> 
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" name="pricing" ng-model="customer.both"
										ng-disabled="disabled"> <i></i> HAZ
									</label> 
								</div>
							</div>
						 	
							<div class="form-group" ng-if="!isEdit"><!-- for add -->
								<label class="col-md-4 control-label"><span
									style="color: red;"></span></label>
								<div class="col-md-5" style=" margin-top: 7px;">
								
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.activeCust" 
											 value="Y" name="activeCust" friendly-name="Active"
											checked="checked" validation="required"> <i></i> Active
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.activeCust" 
											 value="N" name="activeCust" friendly-name="Inactive"
											checked="checked" validation="required"> <i></i> Inactive
										</label>
									</div>
									
								</div>
								
							</div>
							
							<div class="form-group"  ng-if="isEdit && customer.checkHead"  ><!-- only sales head access -->
								<label class="col-md-4 control-label"><span
									style="color: red;"></span></label>
								 <div class="col-md-5" style=" margin-top: 7px;">
								
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.activeCust" 
											 value="Y" name="activeCust" friendly-name="Active"
											checked="checked" validation="required"> <i></i> Active
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.activeCust"
											 value="N" name="activeCust" friendly-name="Inactive" 
											checked="checked" validation="required"> <i></i> Inactive
										</label>
									</div>
									
								</div>
								
							</div>
							
							<div class="form-group" ng-if="isEdit && !customer.checkHead"><!-- disabled for other users -->
								<label class="col-md-4 control-label"><span
									style="color: red;"></span></label>
								<div class="col-md-5" style=" margin-top: 7px;">
								
									<div class="radio radio-inline" style="padding-left: 0px;" >
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.activeCust" disabled="true"  
											 value="Y" name="activeCust" friendly-name="Active"
											checked="checked" validation="required"> <i></i> Active
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio" 
											class="radiobox style-0" ng_model="customer.activeCust" disabled="true"
											 value="N" name="activeCust" friendly-name="Inactive"
											checked="checked" validation="required"> <i></i> Inactive
										</label>
									</div>
									
								</div>
								
							</div>
							
							<div class="form-group" ng-if="customer.activeCust=='N' && customer.checkHead"><!-- add for other users -->
							     <label class="col-md-4 control-label">Reason for Inactivity <span style="color: red;">*</span></label>
								    <div class="col-md-5">
										<selectivity list="inactiveRreason"
											ng-model="customer.inactive_reason"
											property="customer.inactive_reason" id="inactive_reason" data-toggle="tooltip"
											 title="Please Enter inactive_reason of Applicant"
											object="inactive_reason" name="inactive_reason"
											friendly-name="inactive_reason" validation="required"
											form-name="CustomerMasterForm">
										</selectivity>
								</div>
						    </div>
						    
						    <div class="form-group" ng-if="customer.activeCust=='N' && !customer.checkHead && isEdit"><!-- add for other users -->
							     <label class="col-md-4 control-label">Reason for Inactivity <span style="color: red;">*</span></label>
								    <div class="col-md-5">
										<selectivity list="inactiveRreason"
											ng-model="customer.inactive_reason"
											property="customer.inactive_reason" id="inactive_reason" data-toggle="tooltip"
											 title="Please Enter inactive_reason of Applicant"
											object="inactive_reason" name="inactive_reason"
											friendly-name="inactive_reason" validation="required"
											form-name="CustomerMasterForm" disabled = "true">
										</selectivity>
								</div>
						    </div>
						    
						  <!--   <div class="form-group" ng-if="customer.active=='false' && !customer.checkHead && isEdit">disable for other users
							     <label class="col-md-4 control-label">Reason for Inactivity <span style="color: red;">*</span></label>
								    <div class="col-md-5">
										<selectivity list="inactiveRreason"
											ng-model="customer.inactive_reason"
											property="customer.inactive_reason" id="inactive_reason" data-toggle="tooltip"
											 title="Please Enter inactive_reason of Applicant"
											object="inactive_reason" name="inactive_reason"
											friendly-name="inactive_reason" validation="required" disabled="true"
											form-name="CustomerMasterForm">
										</selectivity>
								</div>
						    </div>
						    
						     <div class="form-group" ng-if="customer.active=='false' && customer.checkHead && isEdit"> enable for sales head users
							     <label class="col-md-4 control-label">Reason for Inactivity <span style="color: red;">*</span></label>
								    <div class="col-md-5">
										<selectivity list="inactiveRreason"
											ng-model="customer.inactive_reason"
											property="customer.inactive_reason" id="inactive_reason" data-toggle="tooltip"
											 title="Please Enter inactive_reason of Applicant"
											object="inactive_reason" name="inactive_reason"
											friendly-name="inactive_reason" validation="required" 
											form-name="CustomerMasterForm">
										</selectivity>
								</div>
						    </div> -->
										
										
								
							<div class="form-group" ng-if="userDetails.userId =='SFS0001'" >
							
					        <label class="col-md-4 control-label" ng-if="userDetails.userId =='SFS0001'">
					         BLACKLIST
					        </label>
					        <div class="col-md-5" ng-if="userDetails.userId =='SFS0001' ">
					         <div class="checkbox">
										<label class="i-checks"> <input type="checkbox"
											id="isblock" class="checkbox style-0" name="isblock"
											ng-model="customer.isblock" /> <i></i>
										</label>
									</div>
					        </div>
					      
					       </div> 
					       
					       
					       <div class="form-group">
							
					        <label class="col-md-4 control-label">  Tender Exchange rate
					        </label>
					        <div class="col-md-5" >
					         <div class="checkbox">
										<label class="i-checks"> 
										<input type="checkbox"
											id="istendExRcheck" class="checkbox style-0" name="istendExRcheck"
											ng-model="customer.istendExRcheck" /> 
											<i></i>
										</label>
									</div>
					        </div>
					      
					       </div> 
					       
 					       <div class="form-group" ng-if = "customer.istendExRcheck">
								<label class="col-md-4 control-label">Tender Ex rate (USD)</label>
								<div class="col-md-3">
									<input type="number" class="form-control input-sm "
										id="tenderExrate" name="tenderExrate"
										ng-model="customer.tenderExrate"  
										 friendly-name="Tender Ex Rate" 
 										form-name="CustomerMasterForm" />
 										</div>
										
							</div>
							
							
							<div class="form-group">
								<label class="col-md-4 control-label">Customer Type<span
									style="color: red;">*</span></label>
								<div class="col-md-5" style=" margin-top: 7px;">
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.customerCatType"
											ng-disabled="disabled" value="TD" name="customerCatType" friendly-name="Customer Type" 
											checked="checked" validation="required"> <i></i> Trade Debtors
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.customerCatType"
											ng-disabled="disabled" value="Other" name="customerCatType" friendly-name="Customer Type"
											checked="checked" validation="required"> <i></i> Other
										</label>
									</div>
									
								</div>
								
							</div>
							
							
							<div class="form-group" ng-show="customer.customerCatType == 'Other'">
								<label class="col-md-4 control-label">Vendor<span style="color: red;">*</span></label>
								<div class="col-md-5">
									<selectivity list="vendorList"
										ng-model="customer.vendor"
										property="customer.vendor" id="vendor" data-toggle="tooltip"
 										object="vendor" name="vendor"
										friendly-name="vendor"  
										form-name="CustomerMasterForm"></selectivity>
										
								</div>
							</div>
										
										
					       
							</div>
 					
 					
 					
 					
 					<div class="col-sm-12 col-md-12 col-lg-6">
					<div class="form-group">
								<label class="control-label col-md-4">Address of Customer
								<!-- <span class="error" ng-show="customer.address.$error.maxlength">
                                                              Too long!</span>    -->
                                                              <span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<textarea data-ng-model="customer.address" id="address"
										name="address" 
										class="form-control custom-scroll width_100 text-uppercase"
										rows="2" maxlength="200" friendly-name="Address" data-toggle="tooltip" title="Please Enter Address of Main Office"
										validation="required" >
			            </textarea>
								</div>
							</div>
					<div class="form-group">
								<label class="control-label col-md-4" ng-if="customer.countryname != 'AE'">City<span
									style="color: red;">*</span>
								</label>
								<label class="control-label col-md-4" ng-if="customer.countryname == 'AE'">Emirates<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										  name="city" ng-model="customer.city" 
										 data-toggle="tooltip" title="Please Enter City"
										id="city"  validation="required" 	friendly-name="City"
										form-name="CustomerMasterForm" >
								</div>
							</div>
							
							<div class="form-group">
								<label class="control-label col-md-4">State/Emirate/Province<span
									style="color: red;">*</span>
								</label>
								
								<div class="col-md-5" ng-if="customer.countryname!='IND'">
										<input type="text" class="form-control input-sm text-uppercase"
										id="state" name="state"
										ng-model="customer.state" data-toggle="tooltip" title="Please Enter State"
									 validation="required" 	friendly-name="State"
										form-name="CustomerMasterForm"  />
								</div>
								
								<div class="col-md-5" ng-if="customer.countryname=='IND'">
								
								<input type="text"  placeholder="Please Enter State Here"
										id="state" name="state" class="form-control input-sm"
										ng-model="customer.state"
										property="customer.state" data-toggle="tooltip" title="Please Enter State"
										validation="required" friendly-name="State"
										form-name="CustomerMasterForm"   />
									
								</div>
							</div>
							
							<div class="form-group"  ng-if="customer.countryname!='IN'">
								<label class="control-label col-md-4">ZIP/PINCODE
								</label>
								
								<div class="col-md-5">
										<input type="text" class="form-control input-sm" name="zip"   
									data-toggle="tooltip" title="Please Enter ZIP/PINCODE"
										id="pinCode" ng-model="customer.pinCode" maxlength="50"
											friendly-name="ZIP"
										form-name="CustomerMasterForm"  />
								</div>
							</div>
							
							<div class="form-group"  ng-if="customer.countryname=='IN'">
								<label class="control-label col-md-4">ZIP/PINCODE<span
									style="color: red;">*</span>
								</label>
								
								<div class="col-md-5">
										<input type="text" class="form-control input-sm" name="zip"   
									data-toggle="tooltip" title="Please Enter ZIP/PINCODE"
										id="pinCode" ng-model="customer.pinCode" maxlength="6"
											friendly-name="ZIP"  validation="required"
										form-name="CustomerMasterForm"/>
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-4 control-label">Website of Customer <span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" data-toggle="tooltip" title="Please Enter Website"
									
										ng-model="customer.website" id="website" object="website" name="website"
										friendly-name="Tel Office No" form-name="CustomerMasterForm" friendly-name="Website of Customer" validation="required" form-name="CustomerMasterForm" >
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Key Contact Name<span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" 
										ng-disabled="disabled" name="keyName"  data-toggle="tooltip" title=" Please Enter Contact Name"
										ng-model="customer.keyName" id="keyName" maxlength="20"  friendly-name="Key Contact Name" validation="required" form-name="CustomerMasterForm">
								</div>
							</div>
						
							<div class="form-group">
								<label class="col-md-4 control-label"> Key Contact Number<span
									style="color: red;">*</span> </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="telexno"
										ng-model="customer.telexno" id="telexno" maxlength="40"  data-toggle="tooltip" title=" Mobile No"
										ng-disabled="disabled" friendly-name="Key Contact Number" validation="required" form-name="CustomerMasterForm">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Key Contact E-mail ID  <span
									style="color: red;">*</span> </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="email"   data-toggle="tooltip" title="Please Enter Email"
										ng-model="customer.email" id="email" maxlength="500" friendly-name="Email" validation="required" form-name="CustomerMasterForm"
										
										object="email" name="email"
										> 
								</div>
							</div>
							
							
							
							
								
							
							 
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Notification E-mail ID <span
									style="color: red;">*</span> </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="notifyEmail"   data-toggle="tooltip" title="Please Enter Notify Email"
										ng-model="customer.notifyEmail" id="notifyEmail" maxlength="500" friendly-name="notifyEmail" validation="required"  form-name="CustomerMasterForm"
										placeholder="Separate multiple Email by , "
										object="notifyEmail" name="notifyEmail"
										> 
								</div>
							</div>
							<div class="form-group" ng-if="customer.countryname=='IN'">
							
					        <label class="col-md-4 control-label">
					        NON-GST customer 
					        </label>
					        <div class="col-md-5" ng-if="customer.countryname=='IN'">
					         <div class="checkbox" ng-if="customer.countryname=='IN'">
										<label class="i-checks"> <input type="checkbox"
											id="nongst" class="checkbox style-0" name="nongst"
											ng-model="customer.nongst" /> <i></i>
										</label>
									</div>
					        </div>
					      
					       </div>
					       
					       
					       <div class="form-group" ng-if="customer.nongst==true">
								<label class="control-label col-md-4" ng-if="customer.nongst==true">NON GST Remarks
								<!-- <span class="error" ng-show="customer.address.$error.maxlength">
                                                              Too long!</span>    -->
                                                           
								</label>
								<div class="col-md-5">
									<textarea data-ng-model="customer.nonGstRemarks" id="address"
										name="nonGstRemarks" 
										class="form-control custom-scroll width_100 text-uppercase"
										rows="2" maxlength="200" friendly-name="Remarks" data-toggle="tooltip" title="Please Enter Remarks"
										>
			            </textarea>
								</div>
							</div>
							 <div class="form-group" ng-if="customer.countryname!='AE'">
								<label class="col-md-4 control-label">Tax exempted<span
									style="color: red;">*</span></label>
								<div class="col-md-5" style=" margin-top: 7px;">
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.excemption" friendly-name="Tax exempted"
											ng-disabled="disabled" value="yes" name="excemption"   validation="required"
											checked="checked"> <i></i> Yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.excemption"  friendly-name="Tax exempted"
											ng-disabled="disabled" value="no" name="excemption"  validation="required"
											checked="checked"> <i></i> No
										</label>
									</div>
									
								</div>
								
							</div>
							
							
							<div class="form-group">
								<label class="col-md-4 control-label">SEZ CUSTOMER<span
									style="color: red;">*</span></label>
								<div class="col-md-5" style=" margin-top: 7px;">
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.sezCustomer"
											ng-disabled="disabled" value="yes" name="sezCustomer" friendly-name="SEZ CUSTOMER"
											checked="checked" validation="required"> <i></i> Yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.sezCustomer"
											ng-disabled="disabled" value="no" name="sezCustomer" friendly-name="SEZ CUSTOMER"
											checked="checked" validation="required"> <i></i> No
										</label>
									</div>
									
								</div>
								
							</div>
							
							
							<div class="form-group">
								<label class="col-md-4 control-label">SEZ WP CUSTOMER<span
									style="color: red;">*</span></label>
								<div class="col-md-5" style=" margin-top: 7px;">
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.sezWp"
											ng-disabled="disabled" value="yes" name="sezWp" friendly-name="SEZ WP CUSTOMER" 
											checked="checked" validation="required"> <i></i> Yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.sezWp"
											ng-disabled="disabled" value="no" name="sezWp" friendly-name="SEZ WP CUSTOMER"
											checked="checked" validation="required"> <i></i> No
										</label>
									</div>
									
								</div>
								
							</div>
							</fieldset>
							<fieldset>
							 <legend  style="background:#808080;"><b>Accounts & Finance Details:</b></legend>
							<div class="col-sm-12 col-md-12 col-lg-6">		
							
							<div class="form-group">
								<label class="col-md-4 control-label"   > <b>Invoice Email ID<span
									style="color: red;">*</span></b>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="Fax No"
										ng-disabled="disabled" id="invoiceEmail"  data-toggle="tooltip" title="Please Enter Invoice Email Id"
										ng-model="customer.invoiceEmail" maxlength="500" friendly-name="Invoice Email Id" validation="required"
										form-name="CustomerMasterForm">
								</div>
							</div> 
							
							<div class="form-group">
								<label class="col-md-4 control-label"   ><b>Payment Center</b> <span style="color: red;">*</span>
								</label>
								<div class="col-md-5" >
									<selectivity list="countryList" disabled="disabled"
										ng-model="customer.paymentcenter"  data-toggle="tooltip" title="Please Enter Invoice Email Id"
										property="customer.paymentcenter" id="paymentcenter"
										object="paymentcenter" name="paymentcenter"
										friendly-name="Payment Center" validation="required"
										form-name="CustomerMasterForm"></selectivity>
								</div>
							</div> 
							<div class="form-group">
								<label class="col-md-4 control-label"   > <b>Related Party</b> </label>
								<div class="col-md-5">
									<label class="i-checks"> <input type="checkbox"
										class="checkbox style-0" name="relatedparty"  data-toggle="tooltip" title="Please Enter Related Party"
										ng-disabled="disabled" ng-model="customer.relatedparty">
										<i></i>
									</label>
								</div>
							</div>

							

							<div class="form-group">
								<label class="col-md-4 control-label"  ><b>Payment Type</b> <span
									style="color: red;">*</span></label>
								<div class="col-md-7" style=" margin-top: 7px;">
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng-disabled="disabled"
											ng_model="customer.custType" value="C" name="custType"
											checked="checked"> <i></i> Credit
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng-disabled="disabled"
											ng_model="customer.custType" value="P" name="custType"
											checked="checked"> <i></i> Prior Loading
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng-disabled="disabled"
											ng_model="customer.custType" value="D" name="custType"
											checked="checked"> <i></i> Deposit Cheque
										</label>
									</div>
								</div>
							</div>
							
							
							
				
							
							
						
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6" ng-if = "crCheck">	
					
					<div class="form-group" ng-if = "crCheck">
							
					        <label class="col-md-4 control-label">
					        Credit Customer
					        </label>
					        <div class="col-md-5" >
					         <div class="checkbox">
										<label class="i-checks"> <input type="checkbox"
											id="creditcust" class="checkbox style-0" name="creditcust"
											ng-model="customer.creditcust" /> <i></i>
										</label>
									</div>
					        </div>
					      
					       </div>
						<div class="form-group" ng-if="customer.creditcust==true">
								<label class="col-md-4 control-label"  > <b>Credit Limit Currency<span
									style="color: red;">*</span></b>
								</label>
								<div class="col-md-5">
										<selectivity list="currencyList" property="customer.currency" id="currency"
										ng-model="customer.currency" name="currency"  friendly-name="Credit Limit Currency" validation="required"
										form-name="CustomerMasterForm"></selectivity>
								</div>
								
							</div>
							<div class="form-group" ng-if="customer.creditcust==true">
							
								<label class="col-md-4 control-label"  ><b>Credit Limit (USD)<span
									style="color: red;">*</span></b>
								</label>
								<div class="col-md-5">
									<input type="number" text-align="right" placeholder="0.00"
										class="text-right form-control input-sm pull-right"
										name="crlimit" ng-model="customer.crlimit" id="crlimit"
										ng-disabled="disabled" data-toggle="tooltip" title="Please Enter Cr-Limit(USD)"
										friendly-name="Cr-Limit(USD)"  validation="required"
										form-name="CustomerMasterForm"
										ng-pattern-restrict="^[0-9]*$">
								</div>
							</div>
							<div class="form-group" ng-if="customer.creditcust==true">
								<label class="col-md-4 control-label"   ><b>Credit Days<span
									style="color: red;">*</span></b>
								</label>
								<div class="col-md-5">
									<input type="number" text-align="right" 
										class="text-right form-control input-sm pull-right"
										name="crdays" ng-model="customer.crdays" id="crdays"
									 data-toggle="tooltip" title="Please Enter Credit Days"
									 validation="required" friendly-name="Credit Days"
										form-name="CustomerMasterForm"
										>
								</div>
							</div>
							
							<div class="form-group" ng-if="customer.creditcust==true" >
								<label class="col-md-4 control-label"  > <b>Credit Agreement</b>
												</label>
												<div class="col-md-5">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"
															class="form-control input-sm" friendly-name="File Upload"
															name="excelfile" ng-model="excelfile"
															
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfiles()" data-toggle="tooltip"
																title="Add File" style="height: 36px;">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											
											
											<div style="padding-left: 35%;" ng-repeat="(tIndex, filelist) in customer.files">
							<a id="tbnewExport{{tIndex}}" style="display: none"
								href="filePath/{{customer.custCode}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a>
							<div ng-if="filelist.custCode!=''">
								{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
									style="color: green">{{filelist.filename}}</a>
							</div>

							<div ng-if="filelist.custCode==''">
								{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
								<button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfiles(filelist.filename)"
									data-toggle="tooltip" title="Delete file">
									<i class="fa fa-trash"></i>
								</button>
							</div>

						</div>
											
											
														<div class="form-group" ng-if="customer.creditcust==true">
								<label class="col-md-4 control-label"   > <b>Approved days</b>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="Fax No"
										ng-disabled="disabled" id="customer.approvedDays"  data-toggle="tooltip" 
										ng-model="customer.approvedDays" maxlength="500" friendly-name="Approved Days" validation="required"
										form-name="CustomerMasterForm">
								</div>
							</div> 
							
							
							<div class="form-group" ng-if="customer.creditcust==true">
								<label class="col-md-4 control-label"   > <b>Approved Value</b>
								</label>
								<div class="col-md-5">
									<input type="number" class="form-control input-sm" name="Fax No"
										ng-disabled="disabled" id="customer.approvedValue"  data-toggle="tooltip" 
										ng-model="customer.approvedValue" maxlength="500" friendly-name="Approved Value" validation="required"
										form-name="CustomerMasterForm">
								</div>
							</div> 
							
							
							<div class="form-group" ng-if="customer.creditcust==true">
								<label class="col-md-4 control-label"  > <b>Credit Approved by(Level 1)</b>
								</label>
								<div class="col-md-5">
										<label class="col-md-5 control-label"  style="text-align: left;">{{customer.level1}}</label>
										
											<span class="input-group-btn" ng-if="act && customer.isCreditApp =='Except' ">
															<button class="btn btn-Edit input-sm" type="button"
																ng-click="creditApproved()" data-toggle="tooltip"
																title="creditApprove" style=" height: 30px;width: 40px;margin-top: 30px;background-color: #27c24c">
																<i class="fa fa-check" style="color: #fff; margin-top: -9px;margin-left: -5px;"></i>
															</button>
														</span>	<span class="input-group-btn " ng-if="act && customer.isCreditApp =='Except' ">
															<button class="btn btn-danger input-sm" type="button"
																ng-click="creditReject()" data-toggle="tooltip"
																title="creditReject" style="height: 30px;width: 40px;margin-top: 30px; background-color: #f00;">
																<i class="fa fa-ban" style="color: white;margin-top: -9px;margin-left: -5px;"></i>
															</button>
														</span>
										
										
								</div>
								
							</div>
							
							
							
							
								<div class="form-group" ng-if="customer.creditcust==true">
								<label class="col-md-4 control-label"  > <b>Credit Approved by (Level 2)</b>
								</label>
								<div class="col-md-5">
											<label class="col-md-5 control-label"  style="text-align: left;" >{{customer.level2}}</label>
										
										
											<span class="input-group-btn" ng-if="act && customer.isCreditApp =='Except'">
															<button class="btn btn-Edit input-sm" type="button"
																ng-click="creditApproved()" data-toggle="tooltip"
																title="creditApprove" style=" height: 30px;width: 40px;margin-top: 30px;background-color: #27c24c">
																<i class="fa fa-check" style="color: #fff; margin-top: -9px;margin-left: -5px;"></i>
															</button>
														</span>	<span class="input-group-btn " ng-if="act && customer.isCreditApp =='Except'">
															<button class="btn btn-danger input-sm" type="button"
																ng-click="creditReject()" data-toggle="tooltip"
																title="creditReject" style="height: 30px;width: 40px;margin-top: 30px; background-color: #f00;">
																<i class="fa fa-ban" style="color: white;margin-top: -9px;margin-left: -5px;"></i>
															</button>
														</span>
										
										
								</div>
								
							</div>
							
							
							
							<div class="form-group" ng-if="customer.creditcust==true">
								<label class="col-md-4 control-label"  > <b>Valid Till</b>
												</label>
												<div class="col-md-5">
													<ng-bs3-datepicker data-ng-model="customer.validTill"
										id="validTill" name="validTill" 
										friendly-name="valid Till" />

										</div>
									</div>
									
									
									<div class="form-group" ng-if="customer.creditcust==true">
								<label class="col-md-4 control-label"  > <b>Credit Approved Status</b>
								</label>
								<div class="col-md-5">
									<label class="col-md-5 control-label"  style="text-align: left;" ng-if="isEdit && customer.isCreditApp =='Except'">Not Approved</label>
									<label class="col-md-5 control-label"  style="text-align: left;" ng-if="isEdit && customer.isCreditApp !='Except'">{{customer.isCreditApp}}</label>
								</div>
								
							</div>
							
						
							</div>
							
							</fieldset>
							 <fieldset>
						   <legend style="background:#808080;"><b>Documents Attached:</b></legend>
							<div class="form-group"  ng-if="customer.countryname=='IN'">
								<label class="col-md-4 control-label"> Address Proof
												</label>
												<div class="col-md-5">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"
															class="form-control input-sm" friendly-name="File Upload"
															name="excelfile" ng-model="excelfile"
															
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfiles2()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div style="padding-left: 35%;" ng-repeat="(tIndex, filelist) in customer.files2">
							<a id="tbnewExport{{tIndex}}" style="display: none"
								href="filePath/{{customer.custCode}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a>
							<div ng-if="filelist.custCode!=''">
								{{tIndex+1}} ) <a ng-click="downloadNewFile2(tIndex)"
									style="color: green">{{filelist.filename}}</a>
							</div>

							<div ng-if="filelist.custCode==''">
								{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
								<button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfiles2(filelist.filename)"
									data-toggle="tooltip" title="Delete file">
									<i class="fa fa-trash"></i>
								</button>
							</div>

						</div>
								
							
						
							
							
							
						
								
								
							
								<!-- 
									<div class="form-group">
								<label class="col-md-4 control-label">Tel Office No<span style="color: red;">*</span></label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" data-toggle="tooltip" title="Please Enter Tel Office No"
									
										ng-model="customer.officeno" id="officeno" object="officeno" name="officeno"
										friendly-name="Tel Office No" form-name="CustomerMasterForm" validation="required"  maxlength="40">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Mobile No.</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" 
										ng-disabled="disabled" name="telexno"  data-toggle="tooltip" title=" Please Enter Telex No"
										ng-model="customer.telexno" id="telexno" maxlength="20">
								</div>
							</div>
						
							<div class="form-group">
								<label class="col-md-4 control-label"> Fax No. </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="faxno"
										ng-model="customer.faxno" id="faxno" maxlength="40"  data-toggle="tooltip" title=" Fax No"
										ng-disabled="disabled">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Email ID <span style="color: red;">*</span></label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="email"   data-toggle="tooltip" title="Please Enter Email"
										ng-model="customer.email" id="email" maxlength="50" validation="required" form-name="CustomerMasterForm"
										
										object="email" name="email"
										friendly-name="Email"> 
								</div>
							</div>
							 -->
							
							
							
							  <!--  <div style="color: #0000FF	;font-weight: 400;">
							<b style="
    padding-left: 35%;
">Note:Labels in Blue is for the Use of Finance & Accounts</b>
							</div> -->
							
							
							<br>
                    
							
				
											
					

							
						
							
							
								<!-- 	<div class="form-group" >
								<label class="col-md-4 control-label"  > <b>Credit Agreement</b>
												</label>
												<div class="col-md-5">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"
															class="form-control input-sm" friendly-name="File Upload"
															name="excelfile" ng-model="excelfile"
															
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfiles()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div> -->
						
					
							     <div class="form-group" >
								<label class="col-md-4 control-label"> KYC Doc
												</label>
												<div class="col-md-5">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"
															class="form-control input-sm" friendly-name="File Upload"
															name="excelfile" ng-model="excelfile"
															
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfiles1()" data-toggle="tooltip"
																title="Add File" style="height: 36px;">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
												<div style="padding-left: 35%;" ng-repeat="(tIndex, filelist) in customer.files1">
							<a id="tbnewExport{{tIndex}}" style="display: none"
								href="filePath/{{customer.custCode}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a>
							<div ng-if="filelist.custCode!=''">
								{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
									style="color: green">{{filelist.filename}}</a>
							</div>

							<div ng-if="filelist.custCode==''">
								{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
								<button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfiles1(filelist.filename)"
									data-toggle="tooltip" title="Delete file">
									<i class="fa fa-trash"></i>
								</button>
							</div>

						</div>

							<!-- <div class="form-group">
								<label class="col-md-4 control-label">Attached File
									Format </label>
								<div class="col-md-5" style=" margin-top: 7px;">
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.attachedfile"
											ng-disabled="disabled" value="P" name="attachedfile"
											checked="checked"> <i></i> PDF
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.attachedfile"
											ng-disabled="disabled" value="E" name="attachedfile"
											checked="checked"> <i></i> EDI
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.attachedfile"
											ng-disabled="disabled" value="H" name="attachedfile"
											checked="checked"> <i></i> HTML
										</label>
									</div>
								</div>
							</div> -->
							
							
							
							
							
							
							 <div class="form-group" ng-if="customer.countryname != 'AE'">
								<label class="col-md-4 control-label"> Exemption Supporting Doc
												</label>
												<div class="col-md-5">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"
															class="form-control input-sm" friendly-name="File Upload"
															name="excelfile" ng-model="excelfile"
															
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesTax()" data-toggle="tooltip"
																title="Add File" style="height: 36px;">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
												<div style="padding-left: 35%;" ng-repeat="(tIndex, filelist) in customer.filestax">
							<a id="tbnewExporttax{{tIndex}}" style="display: none"
								href="filePath/{{customer.custCode}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a>
							<div ng-if="filelist.custCode!=''">
								{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
									style="color: green">{{filelist.filename}}</a>
							</div>

							<div ng-if="filelist.custCode==''">
								{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
								<button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfilestax(filelist.filename)"
									data-toggle="tooltip" title="Delete file">
									<i class="fa fa-trash"></i>
								</button>
							</div>

						</div>
							
							
							
							
								
							 <div class="form-group" ng-if="customer.countryname != 'AE'">
								<label class="col-md-4 control-label">Non GST Doc
												</label>
												<div class="col-md-5">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"
															class="form-control input-sm" friendly-name="File Upload"
															name="excelfile" ng-model="excelfile"
															
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesGst()" data-toggle="tooltip"
																title="Add File" style="height: 36px;">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											
											
											
												<div style="padding-left: 35%;" ng-repeat="(tIndex, filelist) in customer.filesgst">
							<a id="tbnewExportgst{{tIndex}}" style="display: none"
								href="filePath/{{customer.custCode}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a>
							<div ng-if="filelist.custCode!=''">
								{{tIndex+1}} ) <a ng-click="downloadNewFileGst(tIndex)"
									style="color: green">{{filelist.filename}}</a>
							</div>

							<div ng-if="filelist.custCode==''">
								{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
								<button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfilesgst(filelist.filename)"
									data-toggle="tooltip" title="Delete file">
									<i class="fa fa-trash"></i>
								</button>
							</div>

						</div>
							
							
							
							
							
								
							
						<!-- 	<div class="form-group">
								<label class="col-md-4 control-label"> Booking Contact
									Person Email </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-disabled="disabled" name="bookingemail"
										ng-model="customer.bookingemail" maxlength="500"
										id="bookingemail">
								</div>
							</div> -->
						<!-- 	<div class="form-group">
								<label class="col-md-4 control-label"> Pricing/Sales
									Contact Person Email </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-disabled="disabled" name="salesemail"
										ng-model="customer.salesemail" maxlength="500"
										id="pricingCntctPrsnEmail">
								</div>
							</div> -->
							<!-- <div class="form-group">
								<label class="col-md-4 control-label"> Operations
									Contact Person Email </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-disabled="disabled" name="operationemail"
										ng-model="customer.operationemail" id="operationemail"
										validator="email" valid-method="submit"
										message-id="operationemail" maxlength="500">
								</div>
							</div> -->
							<!-- <div class="form-group">
								<label class="col-md-4 control-label"> Finance Contact
									Person Email </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-disabled="disabled" name="financeperson"
										ng-model="customer.financeperson" id="financeperson"
										validator="email" valid-method="submit" maxlength="500"
										message-id="financeCntctPrsnEmail">
								</div>
							</div> -->
							

							<!-- <div class="form-group">
								<label class="col-md-4 control-label">Invoice Email ID
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="Fax No"
										ng-disabled="disabled" id="invoiceEmail"  data-toggle="tooltip" title="Please Enter Invoice Email Id"
										ng-model="customer.invoiceEmail" maxlength="500">
								</div>
							</div> 

							<div class="form-group">
								<label class="col-md-4 control-label">Payment Center <span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="countryList" disabled="disabled"
										ng-model="customer.paymentcenter"  data-toggle="tooltip" title="Please Enter Invoice Email Id"
										property="customer.paymentcenter" id="paymentcenter"
										object="paymentcenter" name="paymentcenter"
										friendly-name="Payment Center" validation="required"
										form-name="CustomerMasterForm"></selectivity>
								</div>
							</div>  -->
							
						
<!-- 
							<div class="form-group">
								<label class="col-md-4 control-label">Finance Attn </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="financeattn" ng-model="customer.financeattn"
										id="financeattn" maxlength="20" ng-disabled="disabled">
								</div>
							</div> -->
								<!-- <div class="form-group" >
								<label class="col-md-4 control-label"> KYC Doc
												</label>
												<div class="col-md-5">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"
															class="form-control input-sm" friendly-name="File Upload"
															name="excelfile" ng-model="excelfile"
															
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfiles1()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
												<div style="padding-left: 53%;" ng-repeat="(tIndex, filelist) in customer.files1">
							<a id="tbnewExport{{tIndex}}" style="display: none"
								href="filePath/{{customer.custCode}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a>
							<div ng-if="filelist.custCode!=''">
								{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
									style="color: green">{{filelist.filename}}</a>
							</div>

							<div ng-if="filelist.custCode==''">
								{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
								<button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfiles1(filelist.filename)"
									data-toggle="tooltip" title="Delete file">
									<i class="fa fa-trash"></i>
								</button>
							</div>

						</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Attached File
									Format </label>
								<div class="col-md-5">
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.attachedfile"
											ng-disabled="disabled" value="P" name="attachedfile"
											checked="checked"> <i></i> PDF
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.attachedfile"
											ng-disabled="disabled" value="E" name="attachedfile"
											checked="checked"> <i></i> EDI
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="customer.attachedfile"
											ng-disabled="disabled" value="H" name="attachedfile"
											checked="checked"> <i></i> HTML
										</label>
									</div>
								</div>
							</div> -->
						<!-- 	<div class="form-group">
								<label class="col-md-4 control-label">Email </label>
								<div class="col-md-7">
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" name="booking" ng-model="customer.booking"
										ng-disabled="disabled"> <i></i> Booking
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" name="pricing" ng-model="customer.pricing"
										ng-disabled="disabled"> <i></i> Pricing/Sales
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" name="operations"
										ng-model="customer.operations" ng-disabled="disabled">
										<i></i> Operations
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" name="finance" ng-model="customer.finance"
										ng-disabled="disabled"> <i></i> Finance
									</label>
								</div>
							</div> -->

							<!-- <div class="form-group">
								<label class="col-md-4 control-label">Payment Type </label>
								<div class="col-md-7">
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng-disabled="disabled"
											ng_model="customer.custType" value="C" name="custType"
											checked="checked"> <i></i> Credit
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng-disabled="disabled"
											ng_model="customer.custType" value="P" name="custType"
											checked="checked"> <i></i> Prior Loading
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng-disabled="disabled"
											ng_model="customer.custType" value="D" name="custType"
											checked="checked"> <i></i> Deposit Cheque
										</label>
									</div>
								</div>
							</div> -->
						


						</fieldset>
					</div>
				</div>
				
			
			
			<fieldset>
						  <legend  style="background:#808080;"><b> Details of Departments & Contacts</b></legend>
			<!-- <label class="control-label"><b> Details of Departments & Contacts</b></label> -->
				<div class="table-responsive clear" style="
    height: 290px;
">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1">Select</th>
								
								<th colspan=1 class="width_10 text-center"
									>Name<span
									style="color: red;"> </span></th>
							
								<th colspan=1 class="width_10 text-center">Designation	
									<span style="color: red;"> </span>
								</th>
									<th colspan=1 class="width_10 text-center">Department	
									<span style="color: red;"> </span>
								</th>
								 <th colspan=1 class="width_5 text-center">Mobile No<span
									style="color: red;"> </span></th> 
								 <th colspan=1 class="width_5 text-center">Land Line No.<span
									style="color: red;"> </span></th> 
				 <th colspan=1 class="width_5 text-center">Email ID<span
									style="color: red;"> </span></th> 
									 <th colspan=1 class="width_5 text-center">Date & Month of Birth<span
									style="color: red;"> </span></th> 


							</tr>
						</thead>
						<tbody ng-repeat="(trIndex,row) in customer.customerDtl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>

							<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">

										<input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.name"
												name="name{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(name)'}}" />

										</div>
									</div>
								</td>
									<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">

											<selectivity list="designationList"
												property="row.designation" id="designation{{trIndex}}"
												data-ng-model="row.designation"
												name="designation{{trIndex}}"
											></selectivity>

										</div>
									</div>
								</td>
								<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">

											<selectivity list="departmentList"
												property="row.department" id="department{{trIndex}}"
												data-ng-model="row.department"
												name="department{{trIndex}}"
											></selectivity>

					 					</div>
									</div>
								</td>
								<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">

										<input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.mobileNo"
												name="mobileNo{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(mobileNo)'}}" />

										</div>
									</div>
								</td>
									<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">

										<input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.telNo"
												name="telNo{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(telNo)'}}" />

										</div>
									</div>
								</td>
								<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">

										<input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.emailId"
												name="emailId{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(emailId)'}}" />

										</div>
									</div>
								</td>
								
									<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">

									<ng-bs3-datepicker data-ng-model="row.dob"
										id="dob{{trIndex}}" name="dob{{trIndex}}" 
										friendly-name="{{ 'Row' + $index + '(dob)'}}" />

										</div>
									</div>
								</td>
								<!-- 	<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">
                                             <input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.rfteu"
												name="rfteu{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(rfteu)'}}" />

										</div>
									</div>
								</td>
								 -->
							</tr>
						

						</tbody>
					</table>
					<div class="padding-right-5" id="AddOrRmvebtn">
						<button ng-click="addCredRow(trIndex)" class="btn btn-sm btn-info"
							tooltip="Add Row" ng-disabled="" type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button class="btn btn-sm btn-info" ng-click="addCredRow()"
							style="display: none;" tooltip="ssssss Row" id="buttontemp"
							type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeCredRow()" class="btn btn-sm btn-danger"
							type="button" tooltip="Delete">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>
					<br> <br> <br>
				</div>
			
			
				
		<!-- 	<label class="control-label"><b>Details of Representative</b></label> -->
				<!-- <div class="table-responsive clear">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1">Select</th>
								
								<th colspan=1 class="width_10 text-center"
									>Name<span
									style="color: red;"> </span></th>
							
								 <th colspan=1 class="width_5 text-center">Mobile No<span
									style="color: red;"> </span></th> 
								 <th colspan=1 class="width_5 text-center">Landline No<span
									style="color: red;"> </span></th> 
				 <th colspan=1 class="width_5 text-center">Email Id<span
									style="color: red;"> </span></th> 
									 


							</tr>
						</thead>
						<tbody ng-repeat="(trIndex,row) in customer.customerDtl1">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>

							<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">

										<input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.name"
												name="name{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(name)'}}" />

										</div>
									</div>
								</td>
									
								<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">

										<input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.mobileNo"
												name="mobileNo{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(mobileNo)'}}" />

										</div>
									</div>
								</td>
									<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">

										<input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.telNo"
												name="telNo{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(telNo)'}}" />

										</div>
									</div>
								</td>
								<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">

										<input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.emailId"
												name="emailId{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(emailId)'}}" />

										</div>
									</div>
								</td>
								
									<td class="width_10" >
									<div class="row">
										<div class="col-xs-12">
                                             <input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.rfteu"
												name="rfteu{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(rfteu)'}}" />

										</div>
									</div>
								</td>
								
							</tr>
						

						</tbody>
					</table>
					<div class="padding-right-5" id="AddOrRmvebtn">
						<button ng-click="addCredRow1(trIndex)" class="btn btn-sm btn-info"
							tooltip="Add Row" ng-disabled="" type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button class="btn btn-sm btn-info" ng-click="addCredRow1()"
							style="display: none;" tooltip="ssssss Row" id="buttontemp"
							type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeCredRow1()" class="btn btn-sm btn-danger"
							type="button" tooltip="Delete">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>
					<br> <br> <br>
				</div>
			
			 -->
			
			
			
			</fieldset>
			
				<br>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							
							<button class="btn btn-success" ng-if="!isEdit"
								ng-click="save(CustomerMasterForm,customer)" type="button">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" ng-if="isEdit"
								ng-click="update(CustomerMasterForm,customer)" type="button">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
			
		</div>

	</div>

</div>

</div>
<!-- /wrapper-md -->
<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Customer Master Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='Customer Master Algorithm' class=''
        width='625' height='500' src='assets/algorithm_Docs/Customer_Master_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>
