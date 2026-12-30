<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Customer</label>
        <div class="col-md-7">
          <div class="input-group">
          <selectivity list="mloList" property="transQuot.mloshtname" id="mloshortname_id" ng-model="transQuot.mloshtname" nextvalue="pol_id"></selectivity>
           <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('mloshortname_id','mloshtname')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
          </div>
        </div>
       </div>
              <div class="form-group">
        <label class="col-md-5 control-label">Customer Category</label>
        <div class="col-md-7">
        
  		<div class="input-group">
            <selectivity list="custCategoryList" property="transQuot.custCategory" id="custCategory_id" ng-model="transQuot.custCategory" nextvalue="poliso_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('custCategory_id','custCategory')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
         
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Quotation</label>
        <div class="col-md-7">
        <div id="quotationNo" class="selectivity-input example-input selectivity-slot quotationNo" ><input type="text" class="input-sm selectivity-single-select-input" nextvalue="pod_id"></div>
     <!--    <div class="input-group">       
             <selectivity list="quotation" property="transQuot.quotationNo" id="quotation_id" ng-model="transQuot.quotationNo" nextvalue="pod_id"></selectivity>
               <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('quotation_id','quotationNo')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
             </div>    -->    
        </div>
       </div>
      
          <div class="form-group">
        <label class="col-md-5 control-label">Shipment</label>
        <div class="col-md-7">
          <div class="input-group">
          <selectivity list="termsofshipmentList" property="transQuot.termsofshipment" id="shipment_id" ng-model="transQuot.termsofshipment" nextvalue="validFromDate"></selectivity>
           <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('shipment_id','termsofshipment')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
          </div>
        </div>
       </div>
       
         <div class="form-group">
        <label class="col-md-5 control-label">Created Date </label>
        <div class="col-md-7 inputGroupContainer">
         <!--       <input type="date" class="form-control input-sm" name="validFrom" data-ng-model="transQuot.validFrom"> -->
         <div class="input-group input-append date" id="validCreatedDate">
          <input type="text" class="form-control input-sm" name="validCreated" id="validCreated" ng-model="transQuot.validCreated" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       <div class="form-group " ng-if="companyCode=='C0001'">
								<label for="inputPassword" class="col-md-5 control-label">VERIFIED
									 </label>

								<div class="col-md-7">

									<selectivity list="verifyList"
										property="transQuot.verifyflag" id="Verified_id"
										name="Verified_id" ng-model="transQuot.verifyflag"></selectivity>

								</div>



							</div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">POL</label>
        <div class="col-md-7">
        <div class="input-group">
           <!-- <selectivity list="port" property="transQuot.pol" id="pol_id" ng-model="transQuot.pol" nextvalue="poliso_id"></selectivity>
           <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('pol_id','pol')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span> -->
          
          <select ng-model="transQuot.pol" multiple="multiple" id="pol_id"
										name="pol_id"
										ng-options="option.id as option.text for option in port" nextvalue="poliso_id">
									</select>			
        </div></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">POD</label>
        <div class="col-md-7 " >
       <div class="input-group">
 <!-- <selectivity list="port" property="transQuot.pod" id="pod_id" ng-model="transQuot.pod" nextvalue="podiso_id"></selectivity>
 
    <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('pod_id','pod')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span> -->
          
          <select ng-model="transQuot.pod" multiple="multiple" id="pod_id"
										name="pod_id"
										ng-options="option.id as option.text for option in port" nextvalue="podiso_id">
									</select>	
       </div> </div>
       </div>
         <div class="form-group">
        <label class="col-md-5 control-label">Valid From </label>
        <div class="col-md-7 inputGroupContainer">
         <!--       <input type="date" class="form-control input-sm" name="validFrom" data-ng-model="transQuot.validFrom"> -->
         <div class="input-group input-append date" id="validFromDate">
          <input type="text" class="form-control input-sm" name="validFrom" id="validFrom" ng-model="transQuot.validFrom" placeholder='dd/mm/yyyy' nextvalue="validToDate"/>
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       
     
         	<div class="form-group" >
							
							<label class="col-md-2 control-label"> </label>
								<div class="col-md-7">
								<div class="input-group">
									<label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="transQuot.isactive"  
										 > <i></i>
								</label>
								<label class="control-label">Active </label>
								</div>
								</div>
							</div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
         <div class="form-group">
        <label class="col-md-5 control-label">POL ISO CODE</label>
        <div class="col-md-6">
        <div class="input-group">
           <!-- <selectivity list="portiso" property="transQuot.poliso" id="poliso_id" ng-model="transQuot.poliso" nextvalue="quotationNo"></selectivity>
           <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('poliso_id','poliso')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span> -->
          
          <select ng-model="transQuot.poliso" multiple="multiple" id="poliso_id"
										name="poliso_id"
										ng-options="option.id as option.text for option in portiso" nextvalue="quotationNo">
									</select>	
        </div></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">POD ISO CODE</label>
        <div class="col-md-6 " >
       <div class="input-group">
 <!-- <selectivity list="portiso" property="transQuot.podiso" id="podiso_id" ng-model="transQuot.podiso" nextvalue="shipment_id"></selectivity>
 
    <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('podiso_id','podiso')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span> -->
          
          <select ng-model="transQuot.podiso" multiple="multiple" id="podiso_id"
										name="podiso_id"
										ng-options="option.id as option.text for option in portiso" nextvalue="shipment_id">
									</select>	
       </div> </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Valid To </label>
        <div class="col-md-6 inputGroupContainer">
         <!--    <input type="date" class="form-control input-sm" name="validTo" data-ng-model="transQuot.validTo"> -->
         <div class="input-group input-append date" id="validToDate">
          <input type="text" class="form-control input-sm" name="validTo" id="validTo" ng-model="transQuot.validTo" placeholder='dd/mm/yyyy' nextvalue="search"/>
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       
       	<div class="form-group" >
							
							<label class="col-md-2 control-label"> </label>
								<div class="col-md-7">
								<div class="input-group">
									<label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="transQuot.prmoc"  
										 > <i></i>
								</label>
								<label class="control-label">PRMOC </label>
								</div>
								</div>
							</div>
      </fieldset>
     </div>
    </div>
    <div class="row text-center">
     <div class="row">
      <div class="col-md-12 ">
      <security:authorize access="hasRole('${form_code}_${search}')">
       <button class="btn btn-success" type="button" tooltip="Search" ng-click="search(transQuot)" id ="search">
        <i class="fa fa-search"></i>
       </button>
       </security:authorize>
     
       <%-- <security:authorize access="hasRole('${form_code}_${add}')">
       <button class="btn btn-success" type="button" ng-click="addData()" tooltip="Add">
        <i class="fa fa-plus"></i>
       </button>
       <button class="btn btn-success" style=" background-color: #4A3ADF;" title="ISO Type Add" type="button" ng-click="addDataIso()" tooltip="ISO Type Add">
        <i class="fa fa-plus"></i>
       </button>
       </security:authorize> --%>
         <security:authorize access="hasRole('${form_code}_${modify}')">
        <button class="btn btn-info" type="button" ng-click="bulkModification()" tooltip="bulkModification">
         <i class="fa fa-modify"></i> Bulk Modification
        </button>
       </security:authorize>
        
        <button class="btn btn-success" type="button" ng-click="excelexport(transQuot)" tooltip="bulkprint">
         <i class="fa fa-upload"></i> Excel Export
        </button>
        
         <button class="btn btn-info" type="button" ng-click="resetData()" tooltip="Reset">
        <i class="fa fa-undo"></i>
       </button><div class="excel"></div>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Transhipment Quotation List</a>
    </li>
   </ol>
  </div>
  <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
      <tr role="row">      
       <th class="sorting width_12" st-sort="quotationNo">Quot #</th>
       <th class="sorting width_12" st-sort="quotatondt1">Quot Date</th>
       <th class="sorting width_12" st-sort="quotationType">Quotaton Type</th>       
       <th class="sorting width_15" st-sort="mloName">Customer</th>
        <th class="sorting width_18" st-sort="mloCategory">Customer Category</th>
       
       <th class="sorting width_10" st-sort="payername">Payer</th>
       <th class="sorting width_15" st-sort="termsofshipment">Shipment</th>       
        <th class="sorting width_10" st-sort="pol">POL</th>       
       <th class="sorting width_10" st-sort="pod">POD</th>
       <th class="sorting width_10" st-sort="tendershare">Tender Share</th>
       <th class="sorting width_10" st-sort="containerType">Container Type</th>
       <th class="sorting width_25" st-sort="remarks">Remarks</th>
       <th class="sorting width_10" st-sort="validFrom1">Valid From</th>
       <th class="sorting width_10" st-sort="validTill1">Valid To</th>
       <th class="sorting width_10" st-sort="prmocst">PRMOC</th> 
       
       <th  class="width_25" >Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">
     
       <td>
        <a href ng-click="view(objTranslationItem.quotationNo)">{{objTranslationItem.quotationNo}}</a>
       </td>
       <td>{{objTranslationItem.quotatondt}}</td>
        <td>
        <span tooltip="{{objTranslationItem.quotationType}}" class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
       </td>
     
       <td>
       
        <span tooltip="{{objTranslationItem.mloName}}" class="tool-tip-span">{{objTranslationItem.mloName}}</span>
       </td>
       
      <td>
        <span tooltip="{{objTranslationItem.mloCategory}}" class="tool-tip-span">{{objTranslationItem.mloCategory}}</span>
       </td>
        <td>
        <span tooltip="{{objTranslationItem.payername}}" class="tool-tip-span">{{objTranslationItem.payername}}</span>
       </td>
           <td>
        <span tooltip="{{objTranslationItem.termsofshipment}}" class="tool-tip-span">{{objTranslationItem.termsofshipment}}</span>
       </td>
        <td>{{objTranslationItem.pol}}</td>
         <td>{{objTranslationItem.pod}}</td>
         <td>{{objTranslationItem.tendershare}}</td>
         <td>{{objTranslationItem.containerType}}</td>
       <td>
        <span tooltip="{{objTranslationItem.remarks}}" class="tool-tip-span">{{objTranslationItem.remarks}}</span>
       </td>
       <td>{{objTranslationItem.validFrom}}</td>
       <td>{{objTranslationItem.validTill}}</td>
      <td>{{objTranslationItem.prmocst}}</td>   
       <td class="td-actions text-center" ng-if="objTranslationItem.activeportpair=='Y'">
       <security:authorize access="hasRole('${form_code}_${modify}')" >
        <span data-toggle="tooltip" title="Edit" class="text-left" ng-hide="(objTranslationItem.loginuserlocation=='C0001'
          && objTranslationItem.loginempid!='E276' && objTranslationItem.loginempid!='E046' && objTranslationItem.quotationType=='TENDER') || (objTranslationItem.loginuserlocation=='C0003' && objTranslationItem.approveby=='Y')">
         <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objTranslationItem.quotationNo)" tooltip="Edit"></i>
        </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')" >
        <span  data-toggle="tooltip" title="Invalid"  class="text-center" style="margin-left: 10px;">
         <i class="fa fa-exclamation-circle text-danger-dker text" data-ng-click="deleteRow(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index)" tooltip="Delete"></i>
        </span>
        </security:authorize>
        
         <!-- <security:authorize access="hasRole('${form_code}_${modify}')">
        <span data-toggle="tooltip" title="Save As" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-floppy-o text-info-dker text" data-ng-click="copyRow(objTranslationItem.quotationNo,$index)" tooltip="Delete"></i>
        </span>
        </security:authorize> -->
        
        <security:authorize access="hasRole('${form_code}_${modify}')">
        <span data-toggle="tooltip" title="Save As RR" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-floppy-o text-dark-dker text" data-ng-click="copyAsCustRateRequest(objTranslationItem.quotationNo)" style="color: orange;"></i>
        </span>
        </security:authorize>
        
           <security:authorize access="hasRole('${form_code}_${approve}')">
        <span data-toggle="tooltip" title="VERIFIED" class="text-right" style="margin-left: 10px;" ng-if="objTranslationItem.verifyflag=='Y'">
         <i class="fa fa-check text-success" data-ng-click="verifiedRow()" ></i>
        </span>
        <span data-toggle="tooltip" title="NOT VERIFIED" class="text-right" style="margin-left: 10px;" ng-if="objTranslationItem.verifyflag=='N'">
         <i class="fa fa-check red" data-ng-click="verifyRow('Y',objTranslationItem.quotationNo,objTranslationItem)" ></i>
        </span>
        </security:authorize>
           <security:authorize access="hasRole('${form_code}_${approve}')">
          <span data-toggle="tooltip" title="Mail" class="text-right" style="margin-left: 10px;">
        <i class="icon-envelope red" data-ng-click="sendMail(objTranslationItem.quotationNo)" style="cursor: pointer; color: gray;"></i>
        </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${approve}')">
      <span data-toggle="tooltip" title="Hold" class="text-right" ng-if="!objTranslationItem.holdrelease" >
      <i  class="fa fa-pause"   style="font-size:12px;color:red"  type="button"  ng-click="holdbutton(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index)"></i>  </span>
      <span data-toggle="tooltip" title="Release" class="text-right" ng-if="objTranslationItem.holdrelease">
	  <i  class="fa fa-play" type="button" ng-click="relsbutton(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index)"></i>  </span>
	  </security:authorize>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
   <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div>
<script type="text/ng-template" id="popupctrl">
<div class="padding-0">
<div class="panel panel-default padding-0">
 <div class="panel-heading font-bold">CONFIRMATION</div>
 <div class="panel-body">
  <div><h5>Do You Want Hold This Quotataion.........!<h5></div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="popupctrcheck()">
      <i class="fa fa-check"></i>
      Yes
     </button>
     <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
      <i class="fa fa-close"></i>
      No
     </button>
    </div>
   </div>
  </div>
 </div>
</div>
</div>
</script>
<script type="text/ng-template" id="releasectrl">
<div class="padding-0">
<div class="panel panel-default padding-0">
 <div class="panel-heading font-bold">CONFIRMATION</div>
 <div class="panel-body">
  <div><h5>Do You Want Release This Quotataion.......!<h5></div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="popupctrcheck()">
      <i class="fa fa-check"></i>
      Yes
     </button>
     <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
      <i class="fa fa-close"></i>
      No
     </button>
    </div>
   </div>
  </div>
 </div>
</div>
</div>
</script>