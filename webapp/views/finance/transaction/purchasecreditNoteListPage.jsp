<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.text-wrap{white-space:nowrap;}
.text-wrap-amtusd{  padding: 8px 5px 8px 5px !important;}
#myDIV {
	width: 70%;
	height: 40px;
	background-color: #27c24c21;
	border: 3px dashed blue;
	border-color: green;
	text-align: center;
	color: green;
	font-size: 15px;
	font-family: Arial, Helvetica, sans-serif;
	margin : auto;
}
</style>
<input type="hidden" value="${form_code}" id="form_code_id">
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">

   <%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
   <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
	 <div class="row  m-n">
	  <div class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold" >
	   <state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
	   <!-- <p>
	   <button type="button" class="btn btn-success" data-ng-hide="started" data-ng-click="start()">Start Demo</button>
	   <button type="button" class="btn btn-danger" data-ng-show="started" data-ng-click="stop()">Stop Demo</button>
	  </p> -->
	  </div>
	  <div class="col-md-6 text-right padding-right-0">
	   <div class="row">
	    <div class="col-md-6 p-r-3">
	     <div class="btn btn-sm btn-info">
	      <span ng-click="changeFont(3)" class="inline-block padding-both-side-2">
	       <i class="fa fa-font"></i>
	      </span>
	      <span ng-click="changeFont(1)" class="inline-block padding-both-side-2">
	       <i class="fa fa-plus"></i>
	      </span>
	      <span ng-click="changeFont(2)" class="inline-block padding-both-side-2">
	       <i class="fa fa-minus"></i>
	      </span>
	     </div>
	      <button class="btn btn-sm btn-info" ng-click="refresh()">
	      <i class="icon-refresh"></i>
	     </button>
	      <%-- <security:authorize access="hasRole('${form_code}_${upload}')">
	     <button class="btn btn-sm btn-primary" ng-click="fileUpload()" ng-hide="hideUploadIcon">
	      <span class="fa fa-upload"></span>
	     </button>
	     </security:authorize> --%>
	      <security:authorize access="hasRole('${form_code}_${add}')">
	     <button class="btn btn-sm btn-success" ng-click="add()" ng-hide="hideAddIcon">
	      <span class="fa fa-plus"></span>
	     </button>
	     </security:authorize>
	     <security:authorize access="hasRole('${form_code}_${approve}')">
	     <button class="btn btn-sm btn-dark" ng-click="ApproveCreditNote(displayedCollection)" ng-hide="hideAddIcon">
	      <span class="fa fa-check"></span>
	     </button>
	     </security:authorize>
	     <%--  <security:authorize access="hasRole('${form_code}_${delete}')">
	     <button class="btn btn-sm btn-danger" ng-click="deleteSelected()" ng-hide="hideEditIcon">
	      <span class="fa fa-trash-o"></span>
	     </button>
	     </security:authorize> --%>
	     <!--  <button class="btn btn-sm btn-success"   id="btnStartStopWizard" value="Start Wizard" style="width:35mm" onClick="WizardScriptControl('START_STOP')">Sign
	     
	     </button> -->
	    </div>
	    <div class="col-md-6  p-l-0 p-r-0">
	     <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
	    </div>
	   </div>
	  </div>
	 </div>
	</div>
  </div><!-- /panel-heading -->
  <div class="panel panel-default">
		<div class="form-body form-horizontal" ng-if="userDetails.userId !='E453' && userDetails.userId !='E487' && userDetails.userId !='E880' &&
			userDetails.userId !='E755' && userDetails.userId !='E756' && userDetails.userId !='E766' &&
			userDetails.userId !='E785' && userDetails.userId !='E788'">
			<div class="row m-t-sm">

					<div id="myDIV">
						<h4>Supporting file upload is mandatory in PCN
							generation.</h4>
					</div>
					<br></br>

					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-12 col-md-2 col-lg-2" ng-if="userDetails.userId == 'M003' || userDetails.userId =='M018' || userDetails.userId =='M001'">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">PCN NO</label>
									<div class="col-md-6">

										<selectivity list="reverseList" property="purchasecreditNote.creditNoteNo"
											id="purchasecreditNote.creditNoteNo"></selectivity>


									</div>
								</div>
							</fieldset>
						</div>


						<div class="col-sm-12 col-md-2 col-lg-2" ng-if="userDetails.userId == 'M003' || userDetails.userId =='M018' || userDetails.userId =='M001'"> 


							<button class="btn btn-success" type="button"
								data-ng-click="reverse(purchasecreditNote.creditNoteNo);">Reverse</button>

						</div>
						<div class="col-sm-12 col-md-2 col-lg-2">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Find PCN NO</label>
									<div class="col-md-6">



										<input type="text"
											data-ng-model="purchasecreditNote.invoiceNo"
											class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
									</div>

								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-2 col-lg-2">
							<button class="btn btn-success" type="button"
								data-ng-click="PurSearch();">Search</button>
                        </div>

						<div class="col-sm-12 col-md-2 col-lg-2">
							<button class="btn btn-success" type="button"
								data-ng-click="viewDraft()">View Draft Records</button>
                        </div>

						<div class="col-sm-12 col-md-2 col-lg-2" ng-if="userDetails.userId == 'E108' || userDetails.userId =='E956' || userDetails.userId =='E437' || userDetails.userId =='E1062' || userDetails.userId =='E739' || userDetails.userId =='E699' || userDetails.userId =='E671'  || userDetails.userId =='M001' || userDetails.userId =='E1318'">
							<button class="btn btn-success" type="button"
								data-ng-click="getPendingApprovalList('${form_code}')">
								Pending Approval List</button>
								
							
						
						</div>
								
							<button class="btn btn-success" type="button"
								data-ng-click="viewAllrecords()">
								View all Records</button>
					
						
					</div>
				</div>
				
				<div style="font-size: 14px; padding: 0; color: red;">
			<span> &nbsp;&nbsp;&nbsp; *By default, the list displays only the records for the CURRENT YEAR <b></b> records. use Search button for old<b> </b>Records</b></span><br> 
			<br>
		</div>
			
  <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
      <tr role="row">
       <th class="width_1"></th>
       <th class="sorting width_15" st-sort="">Transaction Number</th>
       <th class="sorting width_10" st-sort="">Transaction Date</th>
       <th class="sorting width_10" st-sort="">Account Head</th>
       <!-- <th class="sorting width_10" st-sort="">Inv No</th>
       <th class="sorting width_10" st-sort="">Location</th>
       <th class="sorting width_15" st-sort="">Company</th> -->
       <th class="sorting width_20 text-wrap" st-sort="">Tc Amount</th>
       <th class="sorting width_20 text-wrap text-wrap-amtusd" st-sort="">Bc Amount </th>
       <!-- <th class="sorting width_40 text-wrap" st-sort="">Approved</th> -->
       <th class="sorting width_40 text-wrap" st-sort="">Created By</th>
       <th class="sorting width_40 text-wrap" st-sort="">Approved By</th>
       <th class="">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objCreditNoteListItem in displayedCollection">
       <!-- <td class="width_1" cs-select="objCreditNoteListItem"></td> -->
       <td class="width_1"> <label class="i-checks m-b-none">
       <input type="checkbox" ng-model="objCreditNoteListItem.select" id="select{{trIndex}}"><i></i></label></td>
      
       <td class="width_15" >
      <!--   <a href="#/transaction/purchasecreditNotelist/view/{{objCreditNoteListItem.creditNoteCode}}">
        <span tooltip="{{objCreditNoteListItem.creditNoteCode}}" class="tool-tip-span" ng-bind="objCreditNoteListItem.creditNoteCode">
         </span>
      	</a> -->
      	<a ng-click="view(objCreditNoteListItem.creditNoteCode)">
			             <span tooltip="{{objCreditNoteListItem.creditNoteCode}}" class="tool-tip-span font-blue">{{objCreditNoteListItem.creditNoteCode}}</span>
			         </a>
       
       </td>
       <td class="width_10" ng-bind="objCreditNoteListItem.creditNoteDate"></td>
       <td class="width_10">
        <span tooltip="{{objCreditNoteListItem.mloName}}" class="tool-tip-span text-wrap" ng-bind="objCreditNoteListItem.mloName"></span>
       </td>
       <!-- <td class="width_10" ng-bind="objCreditNoteListItem.invoiceNo">
       </td>
       <td class="width_10" ng-bind="objCreditNoteListItem.location"></td>
       <td class="width_15">
        	<span tooltip="{{objCreditNoteListItem.company}}" class="tool-tip-span text-wrap" ng-bind="objCreditNoteListItem.company"></span>
       </td> -->
       <td class="width_15 text-right" ng-bind="objCreditNoteListItem.creditAmount | number:2"></td>
       <td class="width_15 text-right" ng-bind="objCreditNoteListItem.creditAmountUSD | number:2"></td>
     <!--   <td class="width_30" ng-bind="objCreditNoteListItem.approveStatus"> -->
       <td class="width_15">
        	<span tooltip="{{objCreditNoteListItem.createdby}}" class="tool-tip-span text-wrap" ng-bind="objCreditNoteListItem.createdby"></span>
       </td>
       <td class="width_15">
        	<span tooltip="{{objCreditNoteListItem.approvedby}}" class="tool-tip-span text-wrap" ng-bind="objCreditNoteListItem.approvedby"></span>
       </td>
       </td>

       <td class="td-actions text-center">
       <a id="RPTExport" style="display: none" ng-href="{{fileName1}}" download="{{fileName}}" ></a> <span ng-if="objCreditNoteListItem.fileexist==true"
										data-ng-click="downloadZip(objCreditNoteListItem.creditNoteCode)"
										id="{{objCreditNoteListItem.creditNoteCode}}" title="download"
										class="glyphicon glyphicon-download-alt"
										style="cursor: pointer; color: orange;"></span>&nbsp;&nbsp;&nbsp; 
										
       <%--  <security:authorize access="hasRole('${form_code}_${modify}')">
        <span class="width_15" data-ng-if="objCreditNoteListItem.approveStatus =='N' ">
         <i class="fa fa-pencil text-success text" data-ng-click="editRowBtn(objCreditNoteListItem.creditNoteCode)" tooltip="Edit"></i>
        </span>
       </security:authorize> --%>
        <security:authorize access="hasRole('${form_code}_${delete}')">
        <span class="width_15" ng-if="objCreditNoteListItem.delete == true">
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objCreditNoteListItem.creditNoteCode,$index)" tooltip="Delete"></i>
        </span>
        </security:authorize>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
   		<!-- <span class="width_10 td-actions b-a r-5x"><i class="fa fa-check text-dark text" data-ng-click="ApproveCreditNote(displayedCollection)" tooltip="Approve"></i></span> -->
		<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  
 <!--  <div id="not_ie_warning" style="display:none" >
        <h2>WARNING:</h2>
        This application is only supported by Internet Explorer<br/>
        (The Javascript uses ActiveX controls which are not supported by alternative browsers such as Firefox)<br/>
      </div>
			<div class="col-md-5" id="sign" style="display:none">
			<div  data-ng-click="DisplaySignatureDetails()" title="Double-click a signature to display its details">
              <object id="sigCtl1" style="width:60mm;height:35mm"
                type="application/x-florentis-signature">
              </object>
            </div> -->
            
           <!--  
            <div style="width:100%">
      <h2>Test Wizard Control</h2>
      <div id="not_ie_warning" style="display:none">
        <h2>WARNING:</h2>
        This application is only supported by Internet Explorer<br/>
        (The Javascript uses ActiveX controls which are not supported by alternative browsers such as Firefox)<br/>
      </div>
      <object id="SigCtl1" style="width:60mm;height:35mm" type="application/x-florentis-signature">
      </object>
      <br/>
      <div id="divWizCtl" style="position:absolute;right:10px;top:10px;display:none;">
        <object id="WizCtl" type="application/x-florentis-wizard" title="Buttons can only be activated on the pad !">
          <param name="BorderStyle" value="5" />
          <param name="Zoom" value="50" />
        </object>
      </div>
    <input type="button" value="About" style="width:35mm" onClick="WizardScriptControl('ABOUT')"
        title="Displays the Help About box" />
      <input type="button" id="btnCapture" value="Start Capture" style="width:35mm" onClick="WizardScriptControl('CAPTURE')"
        title="Starts signature control capture" />
  <input type="button" id="btnStartStopWizard" value="Start Wizard" style="width:35mm" onClick="WizardScriptControl('START_STOP')"
        title="Starts/Stops a Wizard Script" />
      <input type="checkbox" id="chkDisplayWizard" checked="checked"/>Display IE Wizard Control
      <br/>
      <textarea cols="125" rows="15" id="txtDisplay"></textarea>
    </div>
             -->
            
			</div>
 </div>
</div>