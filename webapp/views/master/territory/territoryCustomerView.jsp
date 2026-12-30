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
label.col-md-4.control-label {
    font-weight: bold;
}
</style>


<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/templates/panel-header-form.jsp"%>
	</div>
	<div class="panel-body">
		<tabset justified="true" class="tab-container"
							>
							<tab
							heading="Customer Details" style="background:#5da5d4;font-weight: bold;">
		<form class="form-horizontal" method="POST" name="CustomerMasterForm"
			novalidate>
			<div class="row">
				<!-- <div class="col-sm-12 col-md-12 col-lg-6">
			 -->
						<fieldset>
						  <legend style="background:#808080 ;"><b>Customer Details:</b></legend>
						  <div class="col-sm-12 col-md-12 col-lg-6">
							<div class="form-group" ng-if="isEdit">
							<label class="col-md-4 control-label"> Customer ID 
							</label>
							<!-- <div class="col-md-5">
								<label class="col-md-6 control-label" ng-if="isEdit">{{customer.custCode}}</label>
							</div> -->
							<label class="col-md-2 control-label">{{customer.custCode}}</label>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Category of Applicant</label>
							<div class="col-md-7">
								<div class="checkbox">
									<label class="col-md-1 control-label">{{customer.category}}</label>
								</div>
							</div>
						</div>
						
					
						<div class="form-group">
							<label class="col-md-4 control-label"> Name of the Organisation 
							</label>
							<div class="col-md-5">
							<label class="col-md-12 control-label" style="text-align: left;">{{customer.custname}}</label>
							</div>
										
						</div>
						<div class="form-group">
								<label class="col-md-4 control-label">Trade Name 
								</label>
								<div class="col-md-5">
										<label class="col-md-12 control-label" style="text-align: left;">{{customer.tradename}}</label>
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-4 control-label">Company Constitution 
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.compcons}}</label>
								
								</div>
							</div>
								
								<div class="form-group">
								<label class="col-md-4 control-label">Date of Foundation
								</label>
									<div class="col-md-5">
										<label class="col-md-1 control-label">{{customer.fromDate}}</label>
											
										</div>
							</div>
								<div class="form-group">
								<label class="col-md-4 control-label">TL/CIN/UEN/NIB No
								</label>
								<div class="col-md-5">
												<label class="col-md-1 control-label">{{customer.codeNo}}</label>
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-4 control-label">Company Tax Registration No
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.regNo}}</label>
							
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-4 control-label">Company Transaction Tax No (GST etc.,)
								</label>
								<div class="col-md-5">
											<label class="col-md-1 control-label">{{customer.taxNo}}</label>
								</div>
								</div>
								<div class="form-group">
							<label class="col-md-4 control-label"> VAT Reg. No. </label>
							<div class="col-md-5">
								
									<label class="col-md-1 control-label">{{customer.vatno}}</label>
							</div>
						</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Registration/License No
								</label>
								<div class="col-md-5">
									<label class="col-md-1 control-label">{{customer.licenseNo}}</label>
							
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-4 control-label">	Nature of Business
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.natureofBusiness}}</label>
								
								</div>
							</div>
					
							
							
								
							<div class="form-group">
							<label class="col-md-4 control-label"> Related Party </label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.relatedparty}}</label>
							
							<!-- 	<label class="i-checks"> <input type="checkbox"
									class="checkbox style-0" name="relatedparty" ng-disabled="true"
									ng-model="customer.relatedparty"> <i></i>
								</label> -->
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label">Active </label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.active}}</label>
							<!-- 	<div class="checkbox">
									<label class="i-checks"> <input type="checkbox"
										class="checkbox style-0" ng-disabled="true" name="active"
										ng-model="customer.active"> <i></i>
									</label>
								</div> -->
							</div>
						</div>
						
							
							</div>
							 <div class="col-sm-12 col-md-12 col-lg-6">
							 	<div class="form-group">
							<label class="col-md-4 control-label"> Customer ShortName
								
							</label>
							<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.custshortname}}</label>
						
							</div>
							</div>
							
							 	<div class="form-group">
							<label class="control-label col-md-4" >Address of Main Office 
							<!-- <span class="error" ng-show="customer.address.$error.maxlength">
                                                              Too long!</span>    -->
							</label>
							<div class="col-md-5">
								
							</div>
							<class="col-md-12 control-label" style="text-align: left;">{{customer.address}}</label>
						</div>
						<div class="form-group">
							<label class="control-label col-md-4">Address of Branch Office  <!-- <span class="error" ng-show="customer.address.$error.maxlength">
                                                              Too long!</span>    -->
							</label>
							<div class="col-md-5">
								
							</div>
							<label class="col-md-6 control-label" style="text-align: right;"
							>{{customer.address1}}</label>
						</div>
								<div class="form-group">
							<label class="control-label col-md-4">City<span
								style="color: red;"></span>
							</label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.city}}</label>
								
							</div>
						</div>
								<div class="form-group">
							<label class="control-label col-md-4">Country
							</label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.countryname}}</label>
							
							</div>
						</div>
								<div class="form-group">
							<label class="col-md-4 control-label">Tel Office No </label>
							<div class="col-md-5">
						
										<label class="col-md-12 control-label" style="text-align: left;">{{customer.officeno}}</label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Telex No </label>
							<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.telexno}}</label>
			
							</div>
						</div>
							<div class="form-group">
							<label class="col-md-4 control-label"> Email </label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.email}}</label>
						
							</div>
						</div>
							<div class="form-group">
							<label class="col-md-4 control-label"> Customer Category
							
							</label>
							<div class="col-md-5">
								<!--      <selectivity list="customerCategoryList" property="customer.customer_category" id="customer_category_id"></selectivity> -->
								
										<label class="col-md-1 control-label">{{customer.custcategory}}</label>
							</div>
						</div>
							<div class="form-group">
							<label class="col-md-4 control-label"> Currency 
							</label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.currency}}</label>
							
							</div>
						</div>
						
				
						
						
						<div class="form-group">
							<label class="col-md-4 control-label"> Payment Center
							</label>
							<div class="col-md-5">
							
									
									<label class="col-md-1 control-label">{{customer.paymentcenter}}</label>
							</div>
						</div>
						
							
								
						<div class="form-group">
							<label class="col-md-4 control-label">Cr-Limit(USD) </label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.crlimit}}</label>
						
							</div>
						</div>
							<div class="form-group">
							<label class="col-md-4 control-label"> Fax No </label>
							<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.faxno}}</label>
					
							</div>
							 </div>
							</fieldset>
						
								<!-- <fieldset>
						  <legend style="background:#808080;"> <b>Other Details:</b></legend>
						  <div class="col-sm-12 col-md-12 col-lg-6">
						  	    <div class="form-group">
								<label class="col-md-4 control-label">Name of the Proprietor/ Director / Partner
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.propName}}</label>
								
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-4 control-label">Tel.No of Proprietor/ Director / Partner
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.propNo}}</label>
							
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Email Id of Proprietor/ Director / Partner
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.propid}}</label>
							
								</div>
							</div>
						  <div class="form-group">
								<label class="col-md-4 control-label">Name of Other Director/Partner
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.directorName}}</label>
									
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Tel.No of Other Director/Partner
								</label>
								<div class="col-md-5">
									<label class="col-md-1 control-label">{{customer.directorNo}}</label>
									
								</div>
							</div>
										
						<div class="form-group">
								<label class="col-md-4 control-label">Email Id of Other Director/Partner
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.directorId}}</label>
							
								</div>
							</div>
						
						  </div>
						    <div class="col-sm-12 col-md-12 col-lg-6">
						<div class="form-group">
								<label class="col-md-4 control-label">Name of Authorised Representative
								</label>
								<div class="col-md-5">
									<label class="col-md-12 control-label" style="text-align: left;">{{customer.authorName}}</label>
								

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Email Id of Authorised Representative
								</label>
								<div class="col-md-5">
									<label class="col-md-1 control-label">{{customer.authorId}}</label>
								
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Tel.No of Authorised Representative
								</label>
								<div class="col-md-5">
								<label class="col-md-12 control-label" style="text-align: left;">{{customer.authorNo}}</label>
								
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-4 control-label">Name of Finance & Accounts in-charge 
								</label>
								<div class="col-md-5">
										<label class="col-md-1 control-label">{{customer.acctInName}}</label>
								
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-4 control-label">Tel.No of Finance & Accounts in-charge 
								</label>
								<div class="col-md-5">
									<label class="col-md-1 control-label">{{customer.acctInNameNo}}</label>
									
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-4 control-label">Email Id of Finance & Accounts in-charge 
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.acctInNameId}}</label>
									</div>
						    </div>
						  </fieldset> -->
								
						<fieldset>
						  <legend  style="background:#808080;"><b>Bank Details:</b></legend>
						 <div class="col-sm-12 col-md-12 col-lg-6">
						 	<div class="form-group">
								<label class="col-md-4 control-label">Bank Name
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.bankName}}</label>
									
								</div>
							</div> 
								<div class="form-group">
								<label class="col-md-4 control-label">Branch Name
								</label>
								<div class="col-md-5">
									<label class="col-md-1 control-label">{{customer.branchName}}</label>
								
								</div>
							</div> 
							<div class="form-group">
								<label class="col-md-4 control-label">Swift Address
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.bankAdd}}</label>
									
								</div>
							</div> 
						 </div>
						  <div class="col-sm-12 col-md-12 col-lg-6">
						  	<div class="form-group">
								<label class="col-md-4 control-label">Customer A/C No
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.custAcNo}}</label>
									
								</div>
							</div> 
								<div class="form-group">
								<label class="col-md-4 control-label">IBAN No
								</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.IbanNo}}</label>
								
								</div>
							</div> 
						 </div>
						  </fieldset>
						  <fieldset>
						   <legend style="background:#808080;"><b>Documents Attached:</b></legend>
						    <div class="col-sm-12 col-md-12 col-lg-6">
						    		<div class="form-group" >
								<label class="col-md-4 control-label"> Credit Agreement
												</label>
											
											</div>
											<div style="padding-left: 43%;" ng-repeat="(tIndex, filelist) in customer.files">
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
						
						<br><br>
							<div class="form-group">
							<label class="col-md-4 control-label">Attached File
								Format </label>
								
										<label class="col-md-1 control-label">{{customer.fileformat}}</label>
						<!-- 	<div class="col-md-5">
								<div class="radio radio-inline" style="padding-left: 0px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng_model="customer.attachedfile"
										ng-disabled="true" value="P" name="attachedfile"
										checked="checked"> 
										
										<i></i> PDF
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng_model="customer.attachedfile"
										ng-disabled="true" value="E" name="attachedfile"
										checked="checked"> <i></i> EDI
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng_model="customer.attachedfile"
										ng-disabled="true" value="H" name="attachedfile"
										checked="checked"> <i></i> HTML
									</label>
								</div>
							</div> -->
						</div>
						<br>
						
						<div class="form-group">
							<label class="col-md-4 control-label">Payment Type </label>
							<div class="col-md-7">
				<label class="col-md-1 control-label">{{customer.ctype}}</label>
							
							<!-- 	<div class="radio radio-inline" style="padding-left: 0px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="true"
										ng_model="customer.custType" value="C" name="custType"
										checked="checked"> <i></i> Credit
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="true"
										ng_model="customer.custType" value="P" name="custType"
										checked="checked"> <i></i> Prior Loading
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="true"
										ng_model="customer.custType" value="D" name="custType"
										checked="checked"> <i></i> Deposit Check
									</label>
								</div> -->
							</div>
						</div>
					
						    </div>
						     <div class="col-sm-12 col-md-12 col-lg-6">
						     <div class="form-group" >
								<label class="col-md-4 control-label"> KYC Doc
												</label>
											
											</div>
												<div style="padding-left: 43%;" ng-repeat="(tIndex, filelist) in customer.files1">
							<a id="tbnewExport1{{tIndex}}" style="display: none"
								href="filePath/{{customer.custCode}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a>
							<div ng-if="filelist.custCode!=''">
								{{tIndex+1}} ) <a ng-click="downloadNewFile1(tIndex)"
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
						<br><br>
							<div class="form-group">
							<label class="col-md-4 control-label">Email </label>
							<div class="col-md-7">
											<label class="col-md-1 control-label">{{customer.depttype}}</label>
							
							<!-- 	<label class="i-checks checkbox-inline"> <input
									type="checkbox" name="booking" ng-model="customer.booking"
									ng-disabled="true"> <i></i> Booking
								</label> <label class="i-checks checkbox-inline"> <input
									type="checkbox" name="pricing" ng-model="customer.pricing"
									ng-disabled="true"> <i></i> Pricing/Sales
								</label> <label class="i-checks checkbox-inline"> <input
									type="checkbox" name="operations"
									ng-model="customer.operations" ng-disabled="true"> <i></i>
									Operations
								</label> <label class="i-checks checkbox-inline"> <input
									type="checkbox" name="finance" ng-model="customer.finance"
									ng-disabled="true"> <i></i> Finance
								</label> -->
							</div>
						</div>
						    </div>
						  </fieldset>
								
					<fieldset>
						  <legend  style="background:#808080;"><b>Details of Management& Functionaries:</b></legend>
						<div class="table-responsive">
								<div class="col-md-12" >

									<div st-table="displayedCollection4" st-safe-src="rowCollection4">
										<table class="table table-striped table-hover dataTable no-footer">
											<thead>
											<tr>
					<th rowspan="2"
						class="sorting width_10 padding-both-side-5 text-center">Name</th>
						
					<th class="sorting width_18 padding-both-side-5  text-center"
						rowspan="2">Designation</th>
						<th class="sorting width_10 padding-both-side-5 text-center"
						rowspan="2">Department</th>
					
					<th class="sorting width_10 padding-both-side-5 text-center"
						rowspan="2">Mobile No</th>
					<th class="sorting width_10 padding-both-side-5 text-center"
						rowspan="2">Landline.No</th>
			<!-- 		<th class="sorting width_20 padding-both-side-10 text-center"
						rowspan="4">Bunker</th> -->
					<th class="sorting width_10 padding-both-side-5 text-center"
						rowspan="2">Email id</th>
					<th class="sorting width_10 padding-both-side-5 text-center"
						rowspan="2">Date of Birth</th>
					
				
				</tr>
												
											</thead>
											<tbody ng-repeat="blCharge in displayedCollection4">
												<tr>
												    <td class="text-center">{{blCharge.name}}</td>
												   
													<td class="text-center">{{blCharge.designation}}</td>
													<td class="text-center">{{blCharge.department}}</td>
													
													<td class="text-center">{{blCharge.mobileNo}}</td>
													<td class="text-center">{{blCharge.telNo}}</td>
														<td class="text-center">{{blCharge.emailId}}</td>
											
														<td class="text-center">{{blCharge.dob}}</td>
												</tr>
											
											</tbody>
										</table>
									</div>
									<br>
								</div>
							</div>
						  </fieldset>
						  	  <br><br>
						  <fieldset>
					
						  <legend  style="background:#808080;"><b>Details of Representative:</b></legend>
						<div class="table-responsive">
								<div class="col-md-12" >

									<div st-table="displayedCollection5" st-safe-src="rowCollection5">
										<table class="table table-striped table-hover dataTable no-footer">
											<thead>
											<tr>
					<th rowspan="2"
						class="sorting width_10 padding-both-side-5 text-center">Name</th>
						
				
					<th class="sorting width_10 padding-both-side-5 text-center"
						rowspan="2">Mobile No</th>
					<th class="sorting width_10 padding-both-side-5 text-center"
						rowspan="2">Landline.No</th>
			<!-- 		<th class="sorting width_20 padding-both-side-10 text-center"
						rowspan="4">Bunker</th> -->
					<th class="sorting width_10 padding-both-side-5 text-center"
						rowspan="2">Email id</th>
			
				
				</tr>
												
											</thead>
											<tbody ng-repeat="blCharge in displayedCollection5">
												<tr>
												    <td class="text-center">{{blCharge.name}}</td>
												
													
													<td class="text-center">{{blCharge.mobileNo}}</td>
													<td class="text-center">{{blCharge.telNo}}</td>
														<td class="text-center">{{blCharge.emailId}}</td>
											
														
												</tr>
											
											</tbody>
										</table>
									</div>
									<br>
								</div>
							</div>
						  </fieldset>
					<!-- 	<div class="form-group">
							<label class="control-label col-md-4">State / Religion</label>
							<div class="col-md-5">


								<selectivity list="statelist" property="customer.state"
									id="state" ng-model="customer.state" name="state"
									form-name="CustomerMasterForm" validation="required"
									friendly-name="State"></selectivity>

							</div>
						</div> -->
						
						<!-- <div class="form-group">
							<label class="col-md-4 control-label">Exchange Rate </label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.exchangerate}}</label>
							
							</div>
						</div> -->
						<!-- <div class="form-group">
							<label class="col-md-4 control-label"> Area <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm" id="area"
									name="area" ng-model="customer.area"
									friendly-name="Area" maxlength="50" validation="required"
									ng-disabled="true">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Country Name <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<selectivity list="countryList"
									data-ng-model="customer.countryName"
									property="customer.countryName" id="countryName"
									object="countryName" name="countryName" validation="required"
									friendly-name="Country Name" form-name="CustomerMasterForm"
									disabled="true"></selectivity>
							</div>
						</div>
						
						-->
					<!-- 	<div class="form-group">
							<label class="col-md-4 control-label"> Booking Contact
								Person </label>
							<div class="col-md-5">
										<label class="col-md-1 control-label">{{customer.bookingperson}}</label>
						
							</div>
						</div> -->
					<!-- 	<div class="form-group">
							<label class="col-md-4 control-label"> Pricing/Sales
								Contact Person </label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.salesperson}}</label>
							
							</div>
						</div> -->
						<!-- <div class="form-group">
							<label class="col-md-4 control-label"> Operations Contact
								Person </label>
							<div class="col-md-5">
									<label class="col-md-1 control-label">{{customer.operationperson}}</label>
							
							</div>
						</div> -->
						<!-- <div class="form-group">
							<label class="col-md-4 control-label"> Finance Contact
								Person </label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.financeperson}}</label>
							
							</div>
						</div> -->
						<!-- <div class="form-group">
							<label class="col-md-4 control-label">Tel Number </label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.telnum}}</label>
								
							</div>
						</div> -->
					
					

						

						<!-- <div class="form-group">
							<label class="col-md-4 control-label"> VAT Reg. No. </label>
							<div class="col-md-5">
								
									<label class="col-md-1 control-label">{{customer.vatno}}</label>
							</div>
						</div> -->
					

						
					
					
				
<!-- 				</div>



 -->			
 
 	
 	
 	
 	
 	<div class="col-sm-12 col-md-12 col-lg-6">
					
						
						
						
							
							
						
					
					
					

					<!-- 	<div class="form-group">
							<label class="col-md-4 control-label"> Booking Contact
								Person Email </label>
							<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.bookingemail}}</label>
					
							</div>
						</div> -->
					<!-- 	<div class="form-group">
							<label class="col-md-4 control-label"> Pricing/Sales
								Contact Person Email </label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.salesemail}}</label>
							
							</div>
						</div> -->
						<!-- <div class="form-group">
							<label class="col-md-4 control-label"> Operations Contact
								Person Email </label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.operationemail}}</label>
							
							</div>
						</div> -->
						<!-- <div class="form-group">
							<label class="col-md-4 control-label"> Finance Contact
								Person Email </label>
							<div class="col-md-5">
							<label class="col-md-1 control-label">{{customer.financeperson}}</label>
						
							</div>
						</div> -->
						

						<!-- <div class="form-group">
							<label class="col-md-4 control-label"> Invoice Email Id </label>
							<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.invoiceEmail}}</label>
						
							</div>
						</div> -->

					
							

					<!-- 	<div class="form-group">
							<label class="col-md-4 control-label">Finance Attn </label>
							<div class="col-md-5">
								<label class="col-md-1 control-label">{{customer.financeattn}}</label>
							
							</div>
						</div> -->

					
					




					</fieldset>
				</div>
			</div>
			
			<br>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>
				</div>
			</div>
		</form>
		<!--  </div>
	</div>
	</div> -->
	</tab>
	<tab  heading="Rate Request" style="background:#5da5d4;font-weight: bold;">
						<div class="panel-body">
							<div class="table-responsive">
								<div class="col-md-12" >

									<div st-table="displayedCollection2" st-safe-src="rowCollection2">
										<table class="table table-striped table-hover dataTable no-footer">
											<thead>
												<tr>
												    <th colspan=1 class="width_2" >Quotation No</th>
<!-- 													<th colspan=1 class="width_4">Place of Issue</th>
<!--  -->													<!-- <th colspan=1 class="width_6 text-center">Date of Issue</th> -->
													<th colspan=1 class="width_3 text-center">Quotation Date</th>
												<th colspan=1 class="width_3 text-center">Valid Till</th>
													<th colspan=1 class="width_3 text-center">P.O.L</th>
													<th colspan=1 class="width_3 text-center">P.O.D</th>
													<th colspan=1 class="width_3 text-center">Status</th>
													
												</tr>
											</thead>
											<tbody ng-repeat="blCharge in displayedCollection2">
												<tr>
												    <td class="text-center">{{blCharge.quotationNo}}</td>
													<td class="text-center">{{blCharge.quotationDate}}</td>
													<td class="text-center">{{blCharge.validDate}}</td>
													<td class="text-center">{{blCharge.pol}}</td>
													<td class="text-center">{{blCharge.pod}}</td>
													<td class="text-center">{{blCharge.status}}</td>
												
												</tr>
											
											</tbody>
										</table>
									</div>
									<br>
								</div>
							</div>
						</div>
						</tab>
	<tab  heading="Quotation" style="background:#5da5d4;font-weight: bold;">
						<div class="panel-body">
							<div class="table-responsive">
								<div class="col-md-12" >

									<div st-table="displayedCollection" st-safe-src="rowCollection">
										<table class="table table-striped table-hover dataTable no-footer">
											<thead>
												<tr>
												    <th colspan=1 class="width_2" >Quotation No</th>
<!-- 													<th colspan=1 class="width_4">Place of Issue</th>
<!--  -->													<!-- <th colspan=1 class="width_6 text-center">Date of Issue</th> -->
													<th colspan=1 class="width_3 text-center">Quotation Date</th>
												<th colspan=1 class="width_3 text-center">Valid Till</th>
													<th colspan=1 class="width_3 text-center">P.O.L</th>
													<th colspan=1 class="width_3 text-center">P.O.D</th>
													<th colspan=1 class="width_3 text-center">Status</th>
													
												</tr>
											</thead>
											<tbody ng-repeat="blCharge in displayedCollection">
												<tr>
												    <td class="text-center">{{blCharge.quotationNo}}</td>
													<td class="text-center">{{blCharge.quotationDate}}</td>
													<td class="text-center">{{blCharge.validDate}}</td>
													<td class="text-center">{{blCharge.pol}}</td>
													<td class="text-center">{{blCharge.pod}}</td>
													<td class="text-center">{{blCharge.status}}</td>
												
												</tr>
											
											</tbody>
										</table>
									</div>
									<br>
								</div>
							</div>
						</div>
						</tab>
						
	<tab  heading="Booking" style="background:#5da5d4;font-weight: bold;">
						<div class="panel-body">
							<div class="table-responsive">
								<div class="col-md-12" >

									<div st-table="displayedCollection1" st-safe-src="rowCollection1">
										<table class="table table-striped table-hover dataTable no-footer">
											<thead>
												<tr>
												    <th colspan=1 class="width_2" >Booking No</th>
<!-- 													<th colspan=1 class="width_4">Place of Issue</th>
<!--  -->													<!-- <th colspan=1 class="width_6 text-center">Date of Issue</th> -->
													<th colspan=1 class="width_3 text-center">Booking Date</th>
												<th colspan=1 class="width_3 text-center">Quotation No</th>
													<th colspan=1 class="width_3 text-center">Vessel</th>
													<th colspan=1 class="width_3 text-center">Voyage</th>
											
													
												</tr>
											</thead>
											<tbody ng-repeat="blCharge in displayedCollection1">
												<tr>
												    <td class="text-center">{{blCharge.bookingNo}}</td>
													<td class="text-center">{{blCharge.bookingDate}}</td>
													<td class="text-center">{{blCharge.quotationNo}}</td>
													<td class="text-center">{{blCharge.vessel}}</td>
													<td class="text-center">{{blCharge.voyage}}</td>
												
												
												</tr>
											
											</tbody>
										</table>
									</div>
									<br>
								</div>
							</div>
						</div>
						</tab>
						<tab  heading="Customer Transaction" style="background:#5da5d4;font-weight: bold;">
						<div class="panel-body">
							<div class="table-responsive">
								<div class="col-md-12" >

									<div st-table="displayedCollection3" st-safe-src="rowCollection3">
										<table class="table table-striped table-hover dataTable no-footer">
											<thead>
												<tr>
												    <th colspan=1 class="width_2" >Invoice No</th>
<!-- 													<th colspan=1 class="width_4">Place of Issue</th>
<!--  -->													<!-- <th colspan=1 class="width_6 text-center">Date of Issue</th> -->
													<th colspan=1 class="width_3 text-center">Invoice Date</th>
												<th colspan=1 class="width_3 text-center">BL No</th>
													<th colspan=1 class="width_3 text-center">Currency</th>
										
													
												</tr>
											</thead>
											<tbody ng-repeat="blCharge in displayedCollection3">
												<tr>
												    <td class="text-center">{{blCharge.transactionNo}}</td>
													<td class="text-center">{{blCharge.transactionDate}}</td>
													<td class="text-center">{{blCharge.blNo}}</td>
													<td class="text-center">{{blCharge.currency}}</td>
											
												
												</tr>
											
											</tbody>
										</table>
									</div>
									<br>
								</div>
							</div>
						</div>
						</tab>
						<tab  heading="Billing Vs Remittance" style="background:#5da5d4;font-weight: bold;">
					<div class="panel-body">
			<form class="form-horizontal" name="corgForm" role="form">
				<div class="row ">
					<div class="col-sm-12 col-md-12 col-lg-12">

						<div class="col-sm-2 ">
							<div class="form-group">
								<label class="col-md-4 control-label"> Company <!-- 	<span style="color: red;">*</span> -->
								</label>
								<div class="col-md-8">
									<selectivity list="companyList"
										property="customer.companyCode" id="companyCode"
										object="tempDropDownObj"></selectivity>

								</div>
							</div>
						</div>

						<div class="col-sm-2 ">
							<fieldset>
								<div class="form-group">
									<label class="col-md-3 control-label"> Cust&nbsp;#</label>
									<div class="col-md-8">
										<selectivity list="custmerList" property="customer.custCode"
											id="custCode" object="custCode"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

					
						<div class="col-sm-1 ">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Year </label>
									<div class="col-md-6 col-sm-push-2 nopadding">
										<selectivity list="yearList" property="corgReport.year"
											id="year"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-5">
							<div class="form-group">
								<div class="col-md-12">
									<label class="col-md-3 control-label">From Week </label>
									<div class="col-md-1 nopadding">
										<selectivity list="weekList" property="corgReport.fromWeek"
											id="week"></selectivity>
									</div>
									<label class="col-md-3 control-label"> To Week </label>
									<div class="col-md-1 nopadding">
										<selectivity list="weekList" property="corgReport.toWeek"
											id="week"></selectivity>
									</div>
									<label class="col-md-4 control-label"> {{weekEndDate}}
									</label>
								</div>

							</div>
						</div>
					</div>
				</div>

				<div class="row ">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-2 ">
							<div class="form-group"></div>
						</div>
						<div class="col-sm-2 ">
							<div class="form-group"></div>
						</div>
						<div class="col-sm-2 ">
							<div class="form-group"></div>
						</div>

						<div class="col-sm-1 ">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Last </label>
									<div class="col-md-6 col-sm-push-2 nopadding">
										<input type="text" class="form-control input-sm" ng-model="corgReport.totalWeek" />
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-1 ">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Weeks</label>
									
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4">
							<div class="form-group">
							</div>
						</div>
					</div>
				</div>

				<a id="corgExport" stype="display:none"
					href="filePath/CustomerCard.xls" download="CustomerCard.xls"></a>
			</form>
			<div class="form-actions">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						
							<button class="btn btn-success" type="submit"
								ng-click="viewCorgReportAsOnDate()">
								<i class="fa fa-search"></i>View
							</button>
							<button class="btn btn-success" type="submit"
								ng-click="viewCorgChart()">
								<i class="fa fa-search"></i>View chart
							</button>
							<button class="btn btn-success" type="submit"
								ng-click="viewAgewiseChart()">
								<i class="fa fa-search"></i>View Agewise chart
							</button>
							<button class="btn btn-success" type="submit"
								ng-click="exportCorgReport()">
								<i class="fa fa-search"></i>Export Excel
							</button>
							<button class="btn btn-success" type="submit"
								ng-click="consolidatedView()">
								<i class="fa fa-search"></i>Consolidated
							</button>
						
						<!-- <button class="btn btn-primary" type="submit" ng-click="exportCorgReportAsOnDate()">
	       								<i class="fa fa-search"></i>Export As on Date
	       					</button> -->
						<button class="btn btn-info" type="reset" ng-click="reset()">
							<i class="fa fa-undo"></i> Reset
						</button>
					</div>
				</div>
			</div>

			<div class="panel-body padding-0">
				<!-- <div class="row" ng-if="isChart"> -->
				<br>
				<div class="col-sm-12 col-md-12 col-lg-12"
					ng-show="!isChart && !isChart1">
					<div class="col-sm-1"></div>
					<div class="col-sm-5" ng-if="corgReport.mloCode!=''">
						<label class="col-md-1"><b> MLO:</b></label> <label
							class="col-md-10 control-label"><b>{{corgReport.mloName}}</b></label>
					</div>


					<div class="col-sm-5" ng-if="corgReport.customerCode!=''">
						<fieldset>
							<label class="col-md-1 control-label"><b> Payer:</b></label>
							<div class="col-md-10 form-group form-group-label-left">
								<!-- <label class="col-md-2 col-md-offset-1 control-label  text-left">Payer </label> -->
								<label class="col-md-10 control-label"><b>{{corgReport.payerName}}</b></label>
							</div>

						</fieldset>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3" ng-show="isChart">
					<div class="form-group"
						ng-init="depreciationMethod.valuationType='L'">
						<label class="col-md-2 control-label">Chart</label>
						<div class="radio radio-inline">
							<label class="i-checks"> <input type="radio" class=""
								name="valuationType" ng-click="checkChartType()" value="L"
								id="chartType" ng-model="corgReport.chartType"> <i></i>
								Line
							</label>
						</div>
						<div class="radio radio-inline">
							<label class="i-checks"> <input type="radio" class=""
								name="valuationType" ng-click="checkChartType()" value="B"
								id="chartType" ng-model="corgReport.chartType"> <i></i>
								Bar
							</label>
						</div>
					</div>
				</div>
				<div id="chartContainer" ng-show="isChart">

					<canvas id="corgBar" height="400" width="1200"></canvas>
				</div>

				<!-- <canvas id="myChart"></canvas>
		 -->
				<!-- </div> -->

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-1 col-lg-1"></div>
					<div class="col-sm-12 col-md-10 col-lg-10">

						<div id="secondChart" ng-show="isChart1"
							style="padding-top: 71px; width: 1000px; height: 600px; margin: 2 auto"></div>
					</div>
					<div class="col-sm-12 col-md-1 col-lg-1"></div>
				</div>


				<div class="table-responsive" ng-if="!consolidated">

					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info"
						ng-if="!isChart && !isChart1">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class=" width_9">Week</th>
								<th class=" width_9">Blw 30</th>
								<th class=" width_9">30 -45</th>
								<th class=" width_9">45 - 60</th>
								<th class=" width_9">Abv 60</th>
								<th class=" width_9">Total</th>
								<th class=" width_9">Remittance</th>
								<th class=" width_9">Actual Payment</th>
								<th class=" width_9">Invoicing</th>
								<th class=" width_9">Weekly</th>
								<th class=" width_9">Advance</th>
								<th class=" width_9">Adjusted Advance</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objTranslationItem) in rowCollection">
								<td><span tooltip="{{objTranslationItem.week}}"
									class="tool-tip-span" ng-bind="objTranslationItem.week"></span>
								</td>

								<td class="text-right" ng-click="pending(objTranslationItem,0,30,'')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co30}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co30">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,31,44,'')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co30to45}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co30to45">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,45,59,'')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co45to60}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co45to60">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,60,999,'')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co60Plus}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co60Plus">
	     </span></a></td>
	      <td class="text-right" ng-click="pending(objTranslationItem,0,9999,'')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.totalAmount}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.totalAmount">
	     </span></a></td>
								<td class="text-right">{{objTranslationItem.remittance}}</td>
								<td class="text-right">{{objTranslationItem.payment}}</td>
								<td class="text-right">{{objTranslationItem.invoicing}}</td>
								<td class="text-right">{{objTranslationItem.weekly}}</td>
								<td class="text-right">{{objTranslationItem.advance}}</td>
								<td class="text-right">{{objTranslationItem.adjusted_advance}}
								</td>
							</tr>
						</tbody>
					</table>
				</div>


				<div class="table-responsive" ng-if="consolidated">

					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info"
						ng-if="!isChart && !isChart1">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class="sorting width_9">Week</th>
								<th class="sorting width_9">Blw 30</th>
								<th class="sorting width_9">30 -45</th>
								<th class="sorting width_9">45 - 60</th>
								<th class="sorting width_9">Abv 60</th>
								<th class="sorting width_9">Total</th>
								<th class="sorting width_9">Remittance</th>
								<th class="sorting width_9">Remittance Perma</th>
								<th class="sorting width_9">Remittance Merlion</th>
								<th class="sorting width_9">Actual Payment</th>
								<th class="sorting width_9">Invoicing</th>
								<th class="sorting width_9">Weekly</th>
								<th class="sorting width_9">Advance</th>
								<th class="sorting width_9">Adjusted Advance</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objTranslationItem) in rowCollection">
								<td><span tooltip="{{objTranslationItem.week}}"
									class="tool-tip-span" ng-bind="objTranslationItem.week"></span>
								</td>
<td class="text-right" ng-click="pending(objTranslationItem,0,30,'C')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co30}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co30">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,31,44,'C')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co30to45}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co30to45">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,45,59,'C')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co45to60}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co45to60">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,60,999,'C')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co60Plus}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co60Plus">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,0,9999,'C')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.totalAmount}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.totalAmount">
	     </span></a></td>
								<td class="text-right">{{objTranslationItem.remittance}}</td>
								<td class="text-right">{{objTranslationItem.remittancePerma}}
								</td>
								<td class="text-right">{{objTranslationItem.remittanceMerlin}}
								</td>
								<td class="text-right">{{objTranslationItem.payment}}</td>
								<td class="text-right">{{objTranslationItem.invoicing}}</td>
								<td class="text-right">{{objTranslationItem.weekly}}</td>
								<td class="text-right">{{objTranslationItem.advance}}</td>
								<td class="text-right">{{objTranslationItem.adjusted_advance}}
								</td>
							</tr>
						</tbody>
					</table>
				</div>
		<div class="col-sm-6 col-md-6 col-lg-6">
		      			<fieldset class="b-a">
		      			<legend class="b-a padding-left-10" style=" font-size: 17px;
    font-family: cursive;">Formula Used</legend>
			     			<div class="form-group">
					          <label class="col-md-12 control-label" style=" font-size: 12px;
    font-family: cursive;">
					       
					         		<p>
					         		1. Actual Payment = Sum(Received Amount * (Receipt Date - Invoice Date)) / Remittance 
					         		<br>
					         		
					         		2.  Weekly        = Invoicing - Remittance
					         		</p>
					         		</label>
							
					 			<div class="col-md-4">	
									<button class="btn btn-primary" type="button"
										ng-click="uploadExchangeRate()">Example
									</button>
								</div>
								
								<div class="col-md-12" ng-show="newtable" style=" font-size: 12px;
    font-family: cursive;">	
									<div class="modal-header">Calculation of actual payment days for payment covering more than 1 invoice			
</div>
						<div class="modal-header"> Remittance:  Received Amount = 225<br>
							
</div>
<div class="row">
	<div class="col-lg-12">
		<div class="col-lg-12">
			<div class="table-responsive tr-fixed" style=" font-size: 12px;
    font-family: cursive;">
				<table border=1 cellspacing=0 cellpadding=0 bordercolor="#808080"
					class="table table-striped table-hover dataTable no-footer booksfixed">
					<thead class="tr-thead dataTables-Main-Head">
						<tr>
							<th class="text-center">Description</th>
							<th class="text-center">Received Amount</th>
							<th class="text-center">Payment Days</th>
						</tr>
					</thead>
					<tbody class="tr-tbody">
						<tr class="text-right">
							<td class="text-right">Invoice1</td>
							<td class="text-right">100</td>
							<td class="text-right">91</td>
							
							
						</tr>
						<tr class="text-right">
							<td class="text-right">Invoice2</td>
							<td class="text-right">50</td>
							
							<td class="text-right">80</td>
							
						</tr>
						<tr class="text-right">
							<td class="text-right">Invoice3</td>
							<td class="text-right">75</td>
							
							<td class="text-right">59</td>
							
						</tr>
						
					</tbody>
				</table>
			</div>
		</div>
	</div>
</div>
<div class="tr-thead dataTables-Main-Head" text-align="center" style="
    margin-left: 125px;
">
<br>
Actual Payment = (100 * 91) + (50 * 80) + (75 * 59) / 225 = 78 Days

               
</div>
								</div>
					       	</div>
					       	
				        </fieldset>
	      			</div>
				

			</div>
		</div>
						</tab>
						</tab>
	</tabset>
	</div>
</div>

</div>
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
