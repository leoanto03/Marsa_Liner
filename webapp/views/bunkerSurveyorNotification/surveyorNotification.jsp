 <script type="text/javascript">
 
</script>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
	  <%-- <%@include file="/views/layout/panel-header-no-inputs.jsp"%> --%>
  	  <%@include file="/views/layout/panel-header.jsp"%>   
	<div class="row">
		<div class="col-md-12 ">
			<div class="col-md-4 "></div>
			<div class="col-md-4 "></div>
			<div class="col-md-4 "><button class="btn btn-success pull-right" type="reset" ng-click="shwArranged()">Arranged</button></div>
        </div>
	</div>
	    <input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
				       		<th class="sorting width_5 text_center" st-sort="bunkerConfirmNo">Bunker Conf</th>
				       		<th class="sorting width_5" st-sort="quotationId">Vessel</th>
				       		<th class="sorting width_5" st-sort="bunkerRequestNo">Voyage</th>
				       		<th class=" width_7" st-sort="qdate" colspan="2" style="text-align:center;">Supply Date</th>
				       		<th class="sorting width_10" st-sort="supplierName">Bunker Supplier</th>
				        	<th class="width_5" st-sort="port">Port</th>
				        	<th class="width_8" st-sort="Surveyor">Surveyor</th>
				         	<th class="text-center width_5">Status</th>
				         	<th class="text-center width_15">Email Id</th>
				         	<th class="text-center width_20">Remarks</th>
				      		<th class="text-center width_13">Action</th>
				      		<th class="text-center width_13">Arrange Without Mail</th>
				      	</tr>
				      <tr><th colspan="3"></th><th>From Date</th><th>To Date</th><th colspan="8"></th></tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objItem in displayedCollection ">
						     <td class="sorting width_5" ng-bind="objItem.bunkerConf"></td>
						     <td class="width_5" ng-bind="objItem.vessel"></td>
						     <td class="width_5" ng-bind="objItem.voyage"></td> 
						      <td class="width_7"  ng-bind="objItem.supplierDate"></td>    
						     <td class="width_5"  ng-bind="objItem.supplyDate"></td>
						     <td class="width_10"  ng-bind="objItem.supplierName"></td>
						     <td class="width_5"  ng-bind="objItem.port"></td>
							 <td class="width_8" >
							 <selectivity list="objItem.surveyorList" ng-if="objItem.manageName == '' || objItem.manageName == null"  property="objItem.manageId" id="surveyor_id"></selectivity>
							 <label  ng-if="objItem.manageName != ''">{{objItem.manageName}}</label>
							 </td>
							 <td class="width_5" >
							 <label ng-if="objItem.manageName == '' || objItem.manageName == null">Not Arranged</label>
							 <label  ng-if="objItem.manageName != '' && objItem.manageName != null" style="color:green;font-weight:bold;">Arranged</label>
							 </td>
							 
							   <td class="width_15" >
						 	<input type="text" class="form-control text-left input-sm" 	name="emailId" id="emailId"  ng-model="objItem.emailId"  style=" width: 100px;"/>  
							</td>
							  <td class="width_20" >
					 		<textarea rows="2" cols="15" style='border: 0; overflow: auto;   font-family: "bookman old style"'  name="emailRemarks" id="emailRemarks" ng-model="objItem.emailRemarks" >
							</textarea>
							</td>
							  
							 
							  <td class="td-actions text-center width_13 text-nowrap">
							   	<span title="Arrange Surveyor"  class="edit-button  padding-right-5 ng-scope" data-ng-click="arrangeSurveyor(objItem)" ng-if="objItem.manageName == '' || objItem.manageName == null">
		      				   		<i class="fa  fa-check-circle text-dark text"></i>
		        				</span>
		        				<span title="Resend Mail to Surveyor" class="tool-tip-span font-blue padding-right-5 ng-scope" data-ng-click="resendMailForArrangedSurveyor(objItem)" ng-if="objItem.manageName != '' && objItem.manageName != null">
		      				   		<i class="fa  fa-inbox text-dark text"></i>
		        				</span>
		        				<span  data-ng-if="objItem.filePath === null "  title="Upload" class="tool-tip-span font-blue padding-right-5 ng-scope" data-ng-click="uploadFiles(objItem.bunkerConf)">
		      				   		<i class="fa fa-upload text-dark text" style="color: #D60E0E;"></i>
		        				</span>
		        				<span data-ng-if="objItem.filePath !== null "  title="Download" class="tool-tip-span font-blue padding-right-5 ng-scope " data-ng-click="downloadFiles(objItem.bunkerConf)">
		      				   		<i class="fa fa-download text-dark text" style="color: #10DA10;"></i>
		        				</span>
		        				
		        				<span title="Send Mail to Master"   ng-click="MailToMaster(objItem)">
		      				   		<i class="fa fa-envelope fa-spin text-dark text" style="color: #08A333;"></i></span>
		      				   		<!-- data-ng-click="sendMailToMaster(objItem)"  -->
							 </td>
							 
							  <td class="td-actions text-center width_13 text-nowrap">
							   	<span title="Arrange without Surveyor"  class="edit-button  padding-right-5 ng-scope" data-ng-click="arrangeWithoutSurveyor(objItem, $index)" >
		      				   		<i class="fa fa-check text-danger-dker text"></i>
		        				</span>
		        				
							 </td>							 
							 
							 
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>
 <script type="text/ng-template" id="surveyorfileUpModal">

<div class="modal-header"> File Upload</div>
<div class="row">
	<div class="col-lg-12">
		<div class="col-lg-12">
			<!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
			<input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"   />
		</div>
	</div> 
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="uploadSurveyorFiles(objItem)">OK</button>
	<button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>