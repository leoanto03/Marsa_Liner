<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-0">
    <li>
     <a>Master</a>
    </li>
    <li>
     <a x-ui-sref="app.master.general">General</a>
    </li>
    <li>
     <a x-ui-sref="app.master.general.customercodecreation">Customer/Payer Code Creation</a>
    </li>
    <li>
     <a>Edit</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal" name="CustomerDetEditForm" novalidate method="post">
    
    <div class="form-group">
        <label class="col-md-4 control-label">Type</label>
        <div class="col-md-5">
         <div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="customerDetails.type" value="C"
            name="type" checked="checked">
           <i></i>
           Customer
          </label>
         </div>
         <div class="radio  radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="customerDetails.type" value="P"
            name="type">
           <i></i>
           Payer
          </label>
         </div>
        </div>
       </div>
    
    <div class="row">
       <div class="form-group" ng-if="customerDetails.type == 'C'">
     <div class="col-sm-12 col-md-12 col-lg-6">
      <fieldset>
        
       <div class="form-group" ng-if="customerDetails.edit">
        <label class="col-md-4 control-label">
         Customer Code
        </label>
        <label class="col-md-1 control-label">{{customerDetails.customerCode}}</label>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Customer Name
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="CustomerName"
          ng-model="customerDetails.customerName" id="cusName" validation="required" friendly-name="Customer Name" style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
							<label class="col-md-4 control-label">Legal Status  <span style="color: red;">*</span></label>
							<div class="col-md-7">
								<div class="checkbox">
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="individual"
										ng-model="customerDetails.isIndividual"> <i></i> Individual
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="company"
										ng-model="customerDetails.isCompany"> <i></i> Company
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="partnership"
										ng-model="customerDetails.isPartnership"> <i></i> Partnership
									</label> <label class="i-checks checkbox-inline"
										style="margin-left: 0px"> <input type="checkbox"
										class="checkbox style-0" name="others"
										ng-model="customerDetails.isOthers"> <i></i> Others
									</label>
								</div>
							</div>
						</div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-4">
         Trade Address 
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <textarea ng-model="customerDetails.address" name="Address" class="form-control input-sm resize-none"
          validation="required" friendly-name="Address" id="address"></textarea>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Reg.No / Trade License
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="tradeLicense"
          ng-model="customerDetails.tradeLicense" validation="required" friendly-name="Trade License" id="tradeLicense"
          style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Purpose of Transaction
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="purpose"
          ng-model="customerDetails.purpose" validation="required" friendly-name="purpose" id="purpose"
          style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">City / Country of Incorporation  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="location"
          ng-model="customerDetails.location" validation="required" friendly-name="location" id="location"
          style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Incorporation No  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="incorporationNo"
          ng-model="customerDetails.incorporationNo" validation="required" friendly-name="incorporationNo" id="incorporationNo"
          style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Vat / Gst No  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="vatGst"
          ng-model="customerDetails.vatGst" validation="required" friendly-name="vatGst" id="vatGst"
          style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Principle Business / Activity  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="businessActivity"
          ng-model="customerDetails.businessActivity" validation="required" friendly-name="businessActivity" id="businessActivity"
          style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-4">
         Update Remarks 
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <textarea ng-model="customerDetails.remarks" name="Remarks" class="form-control input-sm resize-none"
          validation="required" friendly-name="Remarks" id="remarks" style="text-align: right;"></textarea>
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-4">
         Information Needed 
        </label>
        <div class="col-md-5">
         <textarea ng-model="customerDetails.informationNeeded" name="InformationNeeded" class="form-control input-sm resize-none"
          validation="required" friendly-name="Information Needed" id="informationNeeded" disabled = "true"></textarea>
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-4 control-label">Approved by Legal</label>
        <div class="col-md-5">
         <div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="customerDetails.legalapprove" value="Y"
            name="type" checked="checked" disabled = "true">
           <i></i>
           Yes
          </label>
         </div>
         <div class="radio  radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="customerDetails.legalapprove" value="N"
            name="type" disabled = "true">
           <i></i>
           NO
          </label>
         </div>
        </div>
       </div>
       
       <div class="form-group" style="MARGIN-LEFT: 8%;">
									<br>
									<div>
										<h1>
											Required Documents to be Uploaded <span style="color: red;">**</span>
										</h1>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Trade license</h3>

										<div class="form-group">
											<div class="col-md-7">
												<div class="input-group">
													<input type="file" class="form-control btn-primary"
														id="fileUploadTL" name="excelfile"
														onchange="angular.element(this).scope().uploadFile(this)" />

													<span class="input-group-btn ">
														<button class="btn btn-info input-sm" type="button"
															ng-click="adduploadfilesTL()" data-toggle="tooltip"
															title="Add File">
															<i class="fa fa-plus"></i>
														</button>
													</span>
												</div>
											</div>
										</div>
										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesTL">
											<a id="tbnewExportTL{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
												ng-click="deleteuploadfilesTL(filelist.filename,tIndex)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Tax certificate</h3>

										<div class="form-group">
											<div class="col-md-7">
												<div class="input-group">
													<input type="file" class="form-control btn-primary"
														id="fileUploadTC" name="excelfile"
														onchange="angular.element(this).scope().uploadFile(this)" />

													<span class="input-group-btn ">
														<button class="btn btn-info input-sm" type="button"
															ng-click="adduploadfilesTC()" data-toggle="tooltip"
															title="Add File">
															<i class="fa fa-plus"></i>
														</button>
													</span>
												</div>
											</div>
										</div>
										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesTC">
											<a id="tbnewExportTC{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
												ng-click="deleteuploadfilesTC(filelist.filename,tIndex)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Ownership certificate (Directors/shareholder details)</h3>

										<div class="form-group">
											<div class="col-md-7">
												<div class="input-group">
													<input type="file" class="form-control btn-primary"
														id="fileUploadOWN" name="excelfile"
														onchange="angular.element(this).scope().uploadFile(this)" />

													<span class="input-group-btn ">
														<button class="btn btn-info input-sm" type="button"
															ng-click="adduploadfilesOWN()" data-toggle="tooltip"
															title="Add File">
															<i class="fa fa-plus"></i>
														</button>
													</span>
												</div>
											</div>
										</div>
										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesOWN">
											<a id="tbnewExportOWN{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
												ng-click="deleteuploadfilesOWN(filelist.filename,tIndex)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Proof of address of the office</h3>

										<div class="form-group">
											<div class="col-md-7">
												<div class="input-group">
													<input type="file" class="form-control btn-primary"
														id="fileUploadAO" name="excelfile"
														onchange="angular.element(this).scope().uploadFile(this)" />

													<span class="input-group-btn ">
														<button class="btn btn-info input-sm" type="button"
															ng-click="adduploadfilesAO()" data-toggle="tooltip"
															title="Add File">
															<i class="fa fa-plus"></i>
														</button>
													</span>
												</div>
											</div>
										</div>
										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesAO">
											<a id="tbnewExportAO{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
												ng-click="deleteuploadfilesAO(filelist.filename,tIndex)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>
									</div>
									<br>
								</div>
       
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-12 col-lg-6">
      <fieldset>
       	<div class="form-group">
									<label class="col-md-4 control-label"> Customer Acting based on Another Person / Company  <span style="color: red;">*</span></label>
									<div class="col-md-5">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng_model="customerDetails.acting"
												value="Y" name="acting"> <i></i>
												Yes
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng_model="customerDetails.acting"
												value="N" name="acting"> <i></i> No
											</label>
										</div>
									</div>
								</div>
								<div class="form-group" ng-if="customerDetails.acting == 'Y'">
		<div class="form-group">
        <label class="col-md-4 control-label">
         Name of Beneficial Principal
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="principal Name" ng-model="customerDetails.principalName" friendly-name="principalName" id="principalName">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Principal Registration No
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="principalNo" ng-model="customerDetails.principalNo" friendly-name="principalNo" id="principalNo"  />
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
        Domicile Country
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="Domicile country" ng-model="customerDetails.domicile"  friendly-name="Domicile"  id="domicile">
        </div>
       </div>
       </div>
       <br>
       <div> <h1>Contact Details of the Customer</h1></div>
       <br>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Contact Person
         <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="contactPerson" ng-model="customerDetails.contactPerson" friendly-name="contactPerson" id="contactPerson">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Telephone / Fax
         <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="teleFax" ng-model="customerDetails.teleFax" friendly-name="teleFax" id="teleFax">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Email / Website
        <span style="color: red;">*</span> </label>
        <div class="col-md-5">
         <input type="email" class="form-control input-sm" name="email" ng-model="customerDetails.email" friendly-name="email" id="email">
        </div>
       </div>
       <div class="form-group"  ng-if="individualReqCopies">
       <br>
       <div> <h3>Required Copies* of Customer Identification Documents (Individual) </h3></div>
							<br>
									<div class="col-md-7">
										<div class="checkbox">
											<label class="i-checks checkbox-inline"> <input
												type="checkbox" class="checkbox style-0" name="reqCopiesId"
												ng-model="customerDetails.reqCopiesId"> <i></i> ID
												Card/Passport/Driving License(DL)
											</label>

											<div class="form-group">
												<label class="col-md-3 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"  id="fileUploadId"
															name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesId()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesId">
								<a id="tbnewExportId{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
											ng-click="deleteuploadfilesId(filelist.filename,filelist.custcode)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
								</div>
								</div>
								</div>
								<br> <br>
									<div class="col-md-7">
										<div class="checkbox">

											<label class="i-checks checkbox-inline"> <input
												type="checkbox" class="checkbox style-0" name="reqCopiesCon"
												ng-model="customerDetails.reqCopiesCon"> <i></i>
												Proof of Domicile Country**
											</label>

											<div class="form-group">
												<label class="col-md-3 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"
															id="fileUploadCon" name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesCon()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>

											<div class=""
												ng-repeat="(tIndex, filelist) in customerDetails.filesCon">
												<a id="tbnewExportCon{{tIndex}}" style="display: none"
													href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
													download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
													href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
													style="color: green">{{filelist.filename}}</a>

												<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
													ng-click="deleteuploadfilesCon(filelist.filename)"
													data-toggle="tooltip" title="Delete file">
													<i class="fa fa-trash"></i>
												</button>
											</div>


										</div>
									</div>
								</div><br>
	  <div class="form-group"  ng-if="companyReqCopies">
									<br>
									<div>
										<h3>Required Copies* of Customer Identification Documents (Company) </h3>
									</div>
									<br>
									<div class="col-md-7">
								<div class="checkbox">
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="individual"
										ng-model="customerDetails.reqCopiesCR"> <i></i> Company Registration (CR)
									</label> 
									
									
									<div class="form-group">
												<label class="col-md-3 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary" id="fileUploadCR"
															name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesCR()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesCR">
								<a id="tbnewExportCR{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
											ng-click="deleteuploadfilesCR(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
								</div>
								</div>
								</div>
								<br> <br>
									<div class="col-md-7">
										<div class="checkbox">
									
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="company"
										ng-model="customerDetails.reqCopiesAP"> <i></i> List & Passport copies of Authorized
									</label>
									
									<div class="form-group">
												<label class="col-md-3 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary" id="fileUploadAP"
															name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesAP()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesAP">
								<a id="tbnewExportAP{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
											ng-click="deleteuploadfilesAP(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
								</div>
								</div>
								</div>
								<br> <br>
									<div class="col-md-7">
										<div class="checkbox">
									
									 <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="partnership"
										ng-model="customerDetails.reqCopiesOC"> <i></i> Ownership Certificate
									</label> 
									
									<div class="form-group">
												<label class="col-md-3 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary" id="fileUploadOC"
															name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesOC()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesOC">
								<a id="tbnewExportOC{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
											ng-click="deleteuploadfilesOC(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
								</div>
								</div>
								</div>
								<br> <br>
									<div class="col-md-7">
										<div class="checkbox">
									
									<label class="i-checks checkbox-inline"
										style="margin-left: 0px"> <input type="checkbox"
										class="checkbox style-0" name="others"
										ng-model="customerDetails.reqCopiesDC"> <i></i> Certificate of Directors
									</label>
									
									<div class="form-group">
												<label class="col-md-3 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary" id="fileUploadDC"
															name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesDC()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesDC">
								<a id="tbnewExportDC{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
											ng-click="deleteuploadfilesDC(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
								</div>
											
											
								</div>
							</div>
						</div>
       </fieldset>
     </div>
     </div>
     
     
     <div class="form-group" ng-if="customerDetails.type == 'P'">
     <div class="col-sm-12 col-md-12 col-lg-6">
      <fieldset>
        
       <div class="form-group" ng-if="customerDetails.edit">
        <label class="col-md-4 control-label">
         Payer Code
        </label>
        <label class="col-md-1 control-label">{{customerDetails.customerCode}}</label>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Payer Name
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="CustomerName"
          ng-model="customerDetails.customerName" id="cusName" validation="required" friendly-name="Customer Name" style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
							<label class="col-md-4 control-label">Legal Status  <span style="color: red;">*</span></label>
							<div class="col-md-7">
								<div class="checkbox">
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="individual"
										ng-model="customerDetails.isIndividual"> <i></i> Individual
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="company"
										ng-model="customerDetails.isCompany"> <i></i> Company
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="partnership"
										ng-model="customerDetails.isPartnership"> <i></i> Partnership
									</label> <label class="i-checks checkbox-inline"
										style="margin-left: 0px"> <input type="checkbox"
										class="checkbox style-0" name="others"
										ng-model="customerDetails.isOthers"> <i></i> Others
									</label>
								</div>
							</div>
						</div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-4">
         Trade Address 
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <textarea ng-model="customerDetails.address" name="Address" class="form-control input-sm resize-none"
          validation="required" friendly-name="Address" id="address"></textarea>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Reg.No / Trade License
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="tradeLicense"
          ng-model="customerDetails.tradeLicense" validation="required" friendly-name="Trade License" id="tradeLicense"
          style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Purpose of Transaction
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="purpose"
          ng-model="customerDetails.purpose" validation="required" friendly-name="purpose" id="purpose"
          style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">City / Country of Incorporation  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="location"
          ng-model="customerDetails.location" validation="required" friendly-name="location" id="location"
          style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Incorporation No  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="incorporationNo"
          ng-model="customerDetails.incorporationNo" validation="required" friendly-name="incorporationNo" id="incorporationNo"
          style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Vat / Gst No  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="vatGst"
          ng-model="customerDetails.vatGst" validation="required" friendly-name="vatGst" id="vatGst"
          style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Principle Business / Activity  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="businessActivity"
          ng-model="customerDetails.businessActivity" validation="required" friendly-name="businessActivity" id="businessActivity"
          style="text-align: right;">
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-4">
         Update Remarks 
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <textarea ng-model="customerDetails.remarks" name="Remarks" class="form-control input-sm resize-none"
          validation="required" friendly-name="Remarks" id="remarks" style="text-align: right;"></textarea>
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-4">
         Information Needed 
        </label>
        <div class="col-md-5">
         <textarea ng-model="customerDetails.informationNeeded" name="InformationNeeded" class="form-control input-sm resize-none"
          validation="required" friendly-name="Information Needed" id="informationNeeded" disabled = "true"></textarea>
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-4 control-label">Approved by Legal</label>
        <div class="col-md-5">
         <div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="customerDetails.legalapprove" value="Y"
            name="type" checked="checked" disabled = "true">
           <i></i>
           Yes
          </label>
         </div>
         <div class="radio  radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="customerDetails.legalapprove" value="N"
            name="type" disabled = "true">
           <i></i>
           NO
          </label>
         </div>
        </div>
       </div>
       
        <div class="form-group" style="MARGIN-LEFT: 8%;">
									<br>
									<div>
										<h1>
											Required Documents to be Uploaded <span style="color: red;">**</span>
										</h1>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Trade license</h3>

										<div class="form-group">
											<div class="col-md-7">
												<div class="input-group">
													<input type="file" class="form-control btn-primary"
														id="fileUploadTL" name="excelfile"
														onchange="angular.element(this).scope().uploadFile(this)" />

													<span class="input-group-btn ">
														<button class="btn btn-info input-sm" type="button"
															ng-click="adduploadfilesTL()" data-toggle="tooltip"
															title="Add File">
															<i class="fa fa-plus"></i>
														</button>
													</span>
												</div>
											</div>
										</div>
										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesTL">
											<a id="tbnewExportTL{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
												ng-click="deleteuploadfilesTL(filelist.filename,tIndex)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Tax certificate</h3>

										<div class="form-group">
											<div class="col-md-7">
												<div class="input-group">
													<input type="file" class="form-control btn-primary"
														id="fileUploadTC" name="excelfile"
														onchange="angular.element(this).scope().uploadFile(this)" />

													<span class="input-group-btn ">
														<button class="btn btn-info input-sm" type="button"
															ng-click="adduploadfilesTC()" data-toggle="tooltip"
															title="Add File">
															<i class="fa fa-plus"></i>
														</button>
													</span>
												</div>
											</div>
										</div>
										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesTC">
											<a id="tbnewExportTC{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
												ng-click="deleteuploadfilesTC(filelist.filename,tIndex)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Ownership certificate (Directors/shareholder details)</h3>

										<div class="form-group">
											<div class="col-md-7">
												<div class="input-group">
													<input type="file" class="form-control btn-primary"
														id="fileUploadOWN" name="excelfile"
														onchange="angular.element(this).scope().uploadFile(this)" />

													<span class="input-group-btn ">
														<button class="btn btn-info input-sm" type="button"
															ng-click="adduploadfilesOWN()" data-toggle="tooltip"
															title="Add File">
															<i class="fa fa-plus"></i>
														</button>
													</span>
												</div>
											</div>
										</div>
										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesOWN">
											<a id="tbnewExportOWN{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
												ng-click="deleteuploadfilesOWN(filelist.filename,tIndex)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Proof of address of the office</h3>

										<div class="form-group">
											<div class="col-md-7">
												<div class="input-group">
													<input type="file" class="form-control btn-primary"
														id="fileUploadAO" name="excelfile"
														onchange="angular.element(this).scope().uploadFile(this)" />

													<span class="input-group-btn ">
														<button class="btn btn-info input-sm" type="button"
															ng-click="adduploadfilesAO()" data-toggle="tooltip"
															title="Add File">
															<i class="fa fa-plus"></i>
														</button>
													</span>
												</div>
											</div>
										</div>
										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesAO">
											<a id="tbnewExportAO{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
												ng-click="deleteuploadfilesAO(filelist.filename,tIndex)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>
									</div>
									<br>
								</div>
       
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-12 col-lg-6">
      <fieldset>
       	<div class="form-group">
									<label class="col-md-4 control-label"> Payer Acting based on Another Person / Company  <span style="color: red;">*</span></label>
									<div class="col-md-5">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng_model="customerDetails.acting"
												value="Y" name="acting"> <i></i>
												Yes
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng_model="customerDetails.acting"
												value="N" name="acting"> <i></i> No
											</label>
										</div>
									</div>
								</div>
								<div class="form-group" ng-if="customerDetails.acting == 'Y'">
		<div class="form-group">
        <label class="col-md-4 control-label">
         Name of Beneficial Principal
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="principal Name" ng-model="customerDetails.principalName" friendly-name="principalName" id="principalName">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Principal Registration No
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="principalNo" ng-model="customerDetails.principalNo" friendly-name="principalNo" id="principalNo"  />
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
        Domicile Country
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="Domicile country" ng-model="customerDetails.domicile"  friendly-name="Domicile"  id="domicile">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
        Payer relationship with the Principal
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="principal Name" ng-model="customerDetails.principalrel" friendly-name="principalrelationship" id="principalrel">
        </div>
       </div>
       </div>
       <br>
       <div> <h1>Contact Details of the Payer</h1></div>
       <br>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Contact Person
        <span style="color: red;">*</span> </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="contactPerson" ng-model="customerDetails.contactPerson" friendly-name="contactPerson" id="contactPerson">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Telephone / Fax
        <span style="color: red;">*</span> </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="teleFax" ng-model="customerDetails.teleFax" friendly-name="teleFax" id="teleFax">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Email / Website
         <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="email" ng-model="customerDetails.email" friendly-name="email" id="email">
        </div>
       </div>
       <div class="form-group"  ng-if="individualReqCopies">
       <br>
       <div> <h3>Required Copies* of Payer Identification Documents (Individual)</h3></div>
							<br>
									<div class="col-md-7">
										<div class="checkbox">
											<label class="i-checks checkbox-inline"> <input
												type="checkbox" class="checkbox style-0" name="reqCopiesId"
												ng-model="customerDetails.reqCopiesId"> <i></i> ID
												Card/Passport/Driving License(DL)
											</label>

											<div class="form-group">
												<label class="col-md-3 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary"  id="fileUploadId"
															name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesId()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesId">
								<a id="tbnewExportId{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
											ng-click="deleteuploadfilesId(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
								</div>
								</div>
								</div>
								<br> <br>
									<div class="col-md-7">
										<div class="checkbox">

											<label class="i-checks checkbox-inline"> <input
												type="checkbox" class="checkbox style-0" name="reqCopiesCon"
												ng-model="customerDetails.reqCopiesCon"> <i></i>
												Proof of Domicile Country**
											</label>

											<div class="form-group">
												<label class="col-md-3 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary" id="fileUploadCon"
															name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesCon()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesCon">
								<a id="tbnewExportCon{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
											ng-click="deleteuploadfilesCon(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
								</div>


										</div>
									</div>
								</div>
	  <div class="form-group"  ng-if="companyReqCopies">
									<br>
									<div>
										<h3>Required Copies* of Payer Identification Documents (Company) </h3>
									</div>
									<br>
									<div class="col-md-7">
								<div class="checkbox">
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="individual"
										ng-model="customerDetails.reqCopiesCR"> <i></i> Company Registration (CR)
									</label> 
									
									
									<div class="form-group">
												<label class="col-md-3 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary" id="fileUploadCR"
															name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesCR()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesCR">
								<a id="tbnewExportCR{{tIndex}}" style="display: none"
										href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
											ng-click="deleteuploadfilesCR(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
								</div>
								</div>
								</div>
								<br> <br>
									<div class="col-md-7">
										<div class="checkbox">
									
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="company"
										ng-model="customerDetails.reqCopiesAP"> <i></i> List & Passport copies of Authorized
									</label>
									
									<div class="form-group">
												<label class="col-md-3 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary" id="fileUploadAP"
															name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesAP()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesAP">
								<a id="tbnewExportAP{{tIndex}}" style="display: none"
										href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
											ng-click="deleteuploadfilesAP(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
								</div>
								</div>
								</div>
								<br> <br>
									<div class="col-md-7">
										<div class="checkbox">
									
									 <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="partnership"
										ng-model="customerDetails.reqCopiesOC"> <i></i> Ownership Certificate
									</label> 
									
									<div class="form-group">
												<label class="col-md-3 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary" id="fileUploadOC"
															name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesOC()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesOC">
								<a id="tbnewExportOC{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
											ng-click="deleteuploadfilesOC(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
								</div>
								</div>
								</div>
								<br> <br>
									<div class="col-md-7">
										<div class="checkbox">
									
									<label class="i-checks checkbox-inline"
										style="margin-left: 0px"> <input type="checkbox"
										class="checkbox style-0" name="others"
										ng-model="customerDetails.reqCopiesDC"> <i></i> Certificate of Directors
									</label>
									
									<div class="form-group">
												<label class="col-md-3 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input type="file" class="form-control btn-primary" id="fileUploadDC"
															name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfilesDC()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesCon">
								<a id="tbnewExportDC{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
											<button class="btn btn-default input-sm" type="button" ng-if = "filelist.flag"
											ng-click="deleteuploadfilesDC(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
								</div>
											
											
								</div>
							</div>
						</div>
       </fieldset>
     </div>
     </div>
     
     
     
     <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button class="btn btn-success" type="button" id="myButton" ng-click="updateData(CustomerDetEditForm,customerDetails)"> <i class="fa fa-save"></i> Update </button>
       <button class="btn btn-success" type="button" id="myButton1" ng-if="noInfo" ng-click="requestForApproval(CustomerDetEditForm,customerDetails,'SR')"> <i class="fa fa-check"></i> Request </button>
       <button class="btn btn-success" type="button" id="myButton1" ng-if="!noInfo" ng-click="requestForApproval(CustomerDetEditForm,customerDetails,'SR')" disabled= true> <i class="fa fa-check"></i> Request </button>
       <button class="btn btn-danger" type="reset" id="myButton2" ng-click="cancel()"> <i class="fa fa-close"></i> Cancel </button>
      </div>
     </div>
    </div>
     </div>
     </form>
  </div>
 </div>
</div>