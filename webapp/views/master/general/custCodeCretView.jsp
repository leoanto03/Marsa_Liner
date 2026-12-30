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
     <a x-ui-sref="app.master.general.customercodecreation">Customer Code Creation</a>
    </li>
    <li>
     <a>View</a>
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
            name="type" checked="checked" disabled = "true">
           <i></i>
           Customer
          </label>
         </div>
         <div class="radio  radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="customerDetails.type" value="P"
            name="type" disabled = "true">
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
          ng-model="customerDetails.customerName" id="cusName" validation="required" friendly-name="Customer Name" style="text-align: right;" disabled = "true">
        </div>
       </div>
       <div class="form-group">
							<label class="col-md-4 control-label">Legal Status  <span style="color: red;">*</span></label>
							<div class="col-md-7">
								<div class="checkbox">
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="individual"
										ng-model="customerDetails.isIndividual" disabled = "true"> <i></i> Individual
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="company"
										ng-model="customerDetails.isCompany" disabled = "true"> <i></i> Company
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="partnership"
										ng-model="customerDetails.isPartnership" disabled = "true"> <i></i> Partnership
									</label> <label class="i-checks checkbox-inline"
										style="margin-left: 0px"> <input type="checkbox"
										class="checkbox style-0" name="others"
										ng-model="customerDetails.isOthers" disabled = "true"> <i></i> Others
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
          validation="required" friendly-name="Address" id="address" style="text-align: right;"  disabled = "true"></textarea>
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
          style="text-align: right;" disabled = "true">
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
          style="text-align: right;" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">City / Country of Incorporation  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="location"
          ng-model="customerDetails.location" validation="required" friendly-name="location" id="location"
          style="text-align: right;" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Incorporation No  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="incorporationNo"
          ng-model="customerDetails.incorporationNo" validation="required" friendly-name="incorporationNo" id="incorporationNo"
          style="text-align: right;" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Vat / Gst No  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="vatGst"
          ng-model="customerDetails.vatGst" validation="required" friendly-name="vatGst" id="vatGst"
          style="text-align: right;" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Principle Business / Activity  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="businessActivity"
          ng-model="customerDetails.businessActivity" validation="required" friendly-name="businessActivity" id="businessActivity"
          style="text-align: right;" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-4">
         Update Remarks 
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <textarea ng-model="customerDetails.remarks" name="Remarks" class="form-control input-sm resize-none"
          validation="required" friendly-name="Remarks" id="remarks" style="text-align: right;"  disabled = "true"></textarea>
        </div>
       </div>
       <div class="form-group" ng-if="customerDetails.userId == 'E276'">
        <label for="inputPassword" class="control-label col-md-4">
         Information Needed 
        </label>
        <div class="col-md-5">
         <textarea ng-model="customerDetails.informationNeeded" name="InformationNeeded" class="form-control input-sm resize-none"
          validation="required" friendly-name="Information Needed" id="informationNeeded" style="text-align: right;"  disabled = "true"></textarea>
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
	
										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesTL">
											<a id="tbnewExportTL{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

										</div>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Tax certificate</h3>

										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesTC">
											<a id="tbnewExportTC{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

										</div>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Ownership certificate (Directors/shareholder details)</h3>

										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesOWN">
											<a id="tbnewExportOWN{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

										</div>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Proof of address of the office</h3>

										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesAO">
											<a id="tbnewExportAO{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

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
												value="Y" name="acting"  disabled = "true"> <i></i>
												Yes
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng_model="customerDetails.acting"
												value="N" name="acting"  disabled = "true"> <i></i> No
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
         <input type="text" class="form-control input-sm" name="principal Name" ng-model="customerDetails.principalName" friendly-name="principalName" id="principalName"   disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Principal Registration No
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="principalNo" ng-model="customerDetails.principalNo" friendly-name="principalNo" id="principalNo"  disabled = "true" />
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
        Domicile Country
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="Domicile country" ng-model="customerDetails.domicile"  friendly-name="Domicile"  id="domicile" disabled = "true">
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
         <input type="text" class="form-control input-sm" name="contactPerson" ng-model="customerDetails.contactPerson" friendly-name="contactPerson" id="contactPerson" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Telephone / Fax
         <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="teleFax" ng-model="customerDetails.teleFax" friendly-name="teleFax" id="teleFax" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Email / Website
        <span style="color: red;">*</span> </label>
        <div class="col-md-5">
         <input type="email" class="form-control input-sm" name="email" ng-model="customerDetails.email" friendly-name="email" id="email" disabled = "true">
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
												ng-model="customerDetails.reqCopiesId" disabled = "true"> <i></i> ID
												Card/Passport/Driving License(DL)
											</label>

											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesId">
								<a id="tbnewExportId{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
								</div>
								<br>
								<br>
										<label class="i-checks checkbox-inline"> <input
												type="checkbox" class="checkbox style-0" name="reqCopiesCon"
												ng-model="customerDetails.reqCopiesCon"  disabled = "true"> <i></i>
												Proof of Domicile Country**
											</label>
											
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesCon">
								<a id="tbnewExportCon{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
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
										ng-model="customerDetails.reqCopiesCR"  disabled = "true"> <i></i> Company Registration (CR)
									</label> 
									
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesCR">
								<a id="tbnewExportCR{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
								</div>
									<br>
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="company"
										ng-model="customerDetails.reqCopiesAP"  disabled = "true"> <i></i> List & Passport copies of Authorized
									</label>
									
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesAP">
								<a id="tbnewExportAP{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
								</div>
									<br>
									 <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="partnership"
										ng-model="customerDetails.reqCopiesOC"  disabled = "true"> <i></i> Ownership Certificate
									</label> 
									
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesOC">
								<a id="tbnewExportOC{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
								</div>
									<br>
									<label class="i-checks checkbox-inline"
										style="margin-left: 0px"> <input type="checkbox"
										class="checkbox style-0" name="others"
										ng-model="customerDetails.reqCopiesDC"  disabled = "true"> <i></i> Certificate of Directors
									</label>
									
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesDC">
								<a id="tbnewExportDC{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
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
          ng-model="customerDetails.customerName" id="cusName" validation="required" friendly-name="Customer Name" style="text-align: right;"  disabled = "true">
        </div>
       </div>
       <div class="form-group">
							<label class="col-md-4 control-label">Legal Status  <span style="color: red;">*</span></label>
							<div class="col-md-7">
								<div class="checkbox">
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="individual"
										ng-model="customerDetails.isIndividual" disabled = "true"> <i></i> Individual
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="company"
										ng-model="customerDetails.isCompany" disabled = "true"> <i></i> Company
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="partnership"
										ng-model="customerDetails.isPartnership" disabled = "true"> <i></i> Partnership
									</label> <label class="i-checks checkbox-inline"
										style="margin-left: 0px"> <input type="checkbox"
										class="checkbox style-0" name="others"
										ng-model="customerDetails.isOthers" disabled = "true"> <i></i> Others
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
          validation="required" friendly-name="Address" id="address" style="text-align: right;" disabled = "true"></textarea>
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
          style="text-align: right;" disabled = "true">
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
          style="text-align: right;" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">City / Country of Incorporation  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="location"
          ng-model="customerDetails.location" validation="required" friendly-name="location" id="location"
          style="text-align: right;" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Incorporation No  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="incorporationNo"
          ng-model="customerDetails.incorporationNo" validation="required" friendly-name="incorporationNo" id="incorporationNo"
          style="text-align: right;" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Vat / Gst No  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="vatGst"
          ng-model="customerDetails.vatGst" validation="required" friendly-name="vatGst" id="vatGst"
          style="text-align: right;" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Principle Business / Activity  <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="businessActivity"
          ng-model="customerDetails.businessActivity" validation="required" friendly-name="businessActivity" id="businessActivity"
          style="text-align: right;" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-4">
         Update Remarks 
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <textarea ng-model="customerDetails.remarks" name="Remarks" class="form-control input-sm resize-none"
          validation="required" friendly-name="Remarks" id="remarks" style="text-align: right;"   disabled = "true"></textarea>
        </div>
       </div>
       <div class="form-group" ng-if="customerDetails.userId == 'E276'">
        <label for="inputPassword" class="control-label col-md-4">
         Information Needed 
        </label>
        <div class="col-md-5">
         <textarea ng-model="customerDetails.informationNeeded" name="InformationNeeded" class="form-control input-sm resize-none"
          validation="required" friendly-name="Information Needed" id="informationNeeded" style="text-align: right;"  disabled = "true"></textarea>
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
	
										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesTL">
											<a id="tbnewExportTL{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

										</div>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Tax certificate</h3>

										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesTC">
											<a id="tbnewExportTC{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

										</div>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Ownership certificate (Directors/shareholder details)</h3>

										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesOWN">
											<a id="tbnewExportOWN{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

										</div>
									</div>
									<br>
									<div class="col-md-7">
										<h3>Proof of address of the office</h3>

										<div class=""
											ng-repeat="(tIndex, filelist) in customerDetails.filesAO">
											<a id="tbnewExportAO{{tIndex}}" style="display: none"
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
												style="color: green">{{filelist.filename}}</a>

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
												value="Y" name="acting"  disabled = "true"> <i></i>
												Yes
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng_model="customerDetails.acting"
												value="N" name="acting"  disabled = "true"> <i></i> No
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
         <input type="text" class="form-control input-sm" name="principal Name" ng-model="customerDetails.principalName" friendly-name="principalName" id="principalName" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Principal Registration No
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="principalNo" ng-model="customerDetails.principalNo" friendly-name="principalNo" id="principalNo" disabled = "true"  />
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
        Domicile Country
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="Domicile country" ng-model="customerDetails.domicile"  friendly-name="Domicile"  id="domicile" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
        Payer relationship with the Principal
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="principal Name" ng-model="customerDetails.principalrel" friendly-name="principalrelationship" id="principalrel" style="text-align: right;" disabled = "true">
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
         <input type="text" class="form-control input-sm" name="contactPerson" ng-model="customerDetails.contactPerson" friendly-name="contactPerson" id="contactPerson" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Telephone / Fax
        <span style="color: red;">*</span> </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="teleFax" ng-model="customerDetails.teleFax" friendly-name="teleFax" id="teleFax" disabled = "true">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Email / Website
         <span style="color: red;">*</span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="email" ng-model="customerDetails.email" friendly-name="email" id="email" disabled = "true">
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
												ng-model="customerDetails.reqCopiesId" disabled = "true"> <i></i> ID
												Card/Passport/Driving License(DL)
											</label>

											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesId">
								<a id="tbnewExportId{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
								</div>
								<br>

											<label class="i-checks checkbox-inline"> <input
												type="checkbox" class="checkbox style-0" name="reqCopiesCon"
												ng-model="customerDetails.reqCopiesCon" disabled = "true"> <i></i>
												Proof of Domicile Country**
											</label>

											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesCon">
								<a id="tbnewExportCon{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
										
								</div>


										</div>
									</div>
								</div><br>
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
										ng-model="customerDetails.reqCopiesCR" disabled = "true"> <i></i> Company Registration (CR)
									</label> 
									
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesCR">
								<a id="tbnewExportCR{{tIndex}}" style="display: none"
										href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
								</div>
									<br>
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="company"
										ng-model="customerDetails.reqCopiesAP" disabled = "true"> <i></i> List & Passport copies of Authorized
									</label>
									
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesAP">
								<a id="tbnewExportAP{{tIndex}}" style="display: none"
										href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
										
								</div>
									<br>
									 <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="partnership"
										ng-model="customerDetails.reqCopiesOC" disabled = "true"> <i></i> Ownership Certificate
									</label> 
									
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesOC">
								<a id="tbnewExportOC{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
								</div>
									<br>
									<label class="i-checks checkbox-inline"
										style="margin-left: 0px"> <input type="checkbox"
										class="checkbox style-0" name="others"
										ng-model="customerDetails.reqCopiesDC" disabled = "true"> <i></i> Certificate of Directors
									</label>
									
											<div class="" ng-repeat="(tIndex, filelist) in customerDetails.filesDC">
								<a id="tbnewExportDC{{tIndex}}" style="display: none"
											href="filePath/{{filelist.custcode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a href="filePath/{{filelist.custcode}}/{{filelist.filename}}" style="color:green">{{filelist.filename}}</a>
											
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
        <button class="btn btn-success" type="button" ng-if="customerDetails.userId == 'M001'" ng-click="requestToPricing(CustomerDetEditForm,customerDetails,'A')"> <i class="fa fa-save"></i> Approve </button>
          <button class="btn btn-info" type="button" ng-if="customerDetails.userId == 'M001'" ng-click="reqInfo(CustomerDetEditForm,customerDetails,'W')"> <i class="fa fa-save"></i> Requires More Information </button>
         <button class="btn btn-danger" type="button" ng-if="customerDetails.userId == 'M001'" ng-click="requestToPricing(CustomerDetEditForm,customerDetails,'R')"> <i class="fa fa-save"></i> Reject </button>
         <button class="btn btn-success" type="button" ng-if="customerDetails.userId == 'M001'" ng-click="convertCustPay(CustomerDetEditForm,customerDetails)"> <i class="fa fa-save"></i> Convert To Customer / Payer </button>
<!--E276 -->
      </div>
     </div>
    </div>
     </div>
     </form>
  </div>
 </div>
</div>