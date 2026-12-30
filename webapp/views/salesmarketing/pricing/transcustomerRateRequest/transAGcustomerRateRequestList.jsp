<style>
.multiselect {
	width: 217px !important
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" ng-submit="search(quotation)">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Rate Req</label>
								<div class="col-md-7">
									<div id="quotationNo"
										class="selectivity-input example-input selectivity-slot ratereq_sel"></div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">

									<selectivity list="mlomastershortname"
										property="quotation.mloshtname" id="mloshortname_id"
										ng-model="quotation.mloshtname"></selectivity>


								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">STATUS</label>
								<div class="col-md-7">
									<selectivity list="statusList" property="quotation.status"
										id="status_id" ng-model="quotation.status"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<selectivity list="polPort" property="quotation.pol"
										id="pol_id" ng-model="quotation.pol"></selectivity>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									<selectivity list="port" property="quotation.pod" id="pod_id"
										ng-model="quotation.pod"></selectivity>
									<!--  <select class="form-control input-sm" id="pod" ng-model="quotation.pod" ng-options="p.portCode for p in port">
          <option value="" selected="selected">Select</option>
         </select> -->
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Valid From </label>
								<div class="col-md-7 inputGroupContainer">

									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control input-sm"
											name="validFrom" id="validFrom"
											ng-model="quotation.validFrom" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">

								<label class="col-md-2 control-label"> </label>
								<div class="col-md-7">
									<div class="input-group" id="active">
										<label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="quotation.isactive">
											<i></i>
										</label> <label class="control-label">Active </label>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL ISO CODE</label>
								<div class="col-md-7">
									<!--      <selectivity list="portiso" property="quotation.poliso" id="poliso_id" ng-model="quotation.poliso" nextvalue="podiso_id"></selectivity> -->
									<select ng-model="poliso" multiple="multiple" id="poliso_id"
										name="poliso_id"
										ng-options="option.id as option.text for option in portiso"
										nextvalue=podiso_id>
									</select>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POD ISO CODE</label>
								<div class="col-md-7">

									<!-- <selectivity list="port" property="pod" id="pod_id" object="quotation.pod"></selectivity> -->
									<!--    <selectivity list="portiso" property="quotation.podiso" id="podiso_id" ng-model="quotation.podiso"  nextvalue="payer_id"></selectivity> -->
									<select ng-model="podiso" multiple="multiple" id="podiso_id"
										name="podiso_id"
										ng-options="option.id as option.text for option in portiso"
										nextvalue=payer_id>
									</select>

								</div>
							</div>


							<div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-7 inputGroupContainer">

									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="quotation.validTo"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>

				</div>


				<div class="row text-center">
					<div class="row">
						<div class="col-md-12 ">
							<div class="col-md-1 ">

								<span class="padding-left-10"> <a
									class="btn btn-success btn-sm"
									data-ng-click="helpVideo('Customer_Rate_Request','Customer Rate Request Help')">Help
										video </a>
								</span>
							</div>
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="submit" tooltip="Search">
									<i class="fa fa-search"></i>
								</button>
							</security:authorize>
							<button class="btn btn-info" type="button" tooltip="Reset"
								ng-click="resetData()">
								<i class="fa fa-undo"></i>
							</button>

<%-- 							<security:authorize access="hasRole('${form_code}_${add}')"> --%>
<!-- 								<button class="btn btn-primary" type="button" title="Add" -->
<!-- 									ng-click="addData()" tooltip="Add"> -->
<!-- 									<i class="fa fa-plus"></i> -->
<!-- 								</button> -->
<!-- 								<button class="btn btn-success" title="ISO Type Add" -->
<!-- 									type="button" ng-click="addDataIso()" tooltip="ISO Type Add"> -->
<!-- 									<i class="fa fa-plus"></i> -->
<!-- 								</button> -->
<%-- 							</security:authorize> --%>
<%-- 							<security:authorize access="hasRole('${form_code}_${modify}')"> --%>
<!-- 								<button class="btn btn-info" type="button" -->
<!-- 									ng-click="bulkModification()" tooltip="bulkModification"> -->
<!-- 									<i class="fa fa-modify"></i> Bulk Modification -->
<!-- 								</button> -->
<%-- 							</security:authorize> --%>
<!-- 							<button class="btn btn-dafault" type="button" ng-click="excel()" -->
<!-- 								tooltip="Add">Excel Export</button> -->
<%-- 							<security:authorize access="hasRole('${form_code}_${send_mail}')"> --%>
<!-- 								<button class="btn btn-info" type="button" -->
<!-- 									ng-click="sendBulkMail()" tooltip="File Upload"> -->
<!-- 									<i class="fa fa-envelope "></i> Bulk Mail -->
<!-- 								</button> -->
<%-- 							</security:authorize> --%>
<!-- 							<div class="excelfile"></div> -->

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
				<li><a>T/S Customer Rate Req List</a></li>
			</ol>
		</div>
		<div class="panel-body" st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr role="row">
							<th class="width_1"></th>
							<th class="sorting width_12" st-sort="quotationNo">Request
								Id</th>
							<th class="sorting width_12" st-sort="quotatondt1">Request
								Date</th>
							<th class="sorting width_12" st-sort="quotatonType">Request
								Type</th>
							<th class="sorting width_20" st-sort="mloName">Customer</th>
							<th class="sorting width_18" st-sort="mloName">Customer
								Category</th>
							<th class="sorting width_18" st-sort="payername">Payer</th>
							<th class="sorting width_5" st-sort="termsofshipment">Shipment</th>
							<th class="sorting width_20" st-sort="pol">POL</th>
							<th class="sorting width_20" st-sort="pod">POD</th>
							<th class="sorting width_20" st-sort="pod">Tender Share</th>
							<th class="sorting width_5" st-sort="containerType">Container
								Type</th>
							<th class="sorting width_20" st-sort="remarks">Remarks</th>
							<th class="sorting width_10" st-sort="validFrom">Valid From</th>
							<th class="sorting width_5" st-sort="validTill">Valid To</th>
							<th class="sorting width_10" st-sort="validFrom">Email Id</th>
							<th class="sorting width_5" st-sort="attachedfile">Attached
								File</th>
							<th class="sorting width_10" st-sort="custQuotation">Quotation</th>
							<th class="sorting width_18" st-sort="reqStatus">Cust.
								Response</th>
							<th class="sorting width_18" st-sort="reqStatus">ACCEPT/REJECT</th>
							<th>Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objTranslationItem in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" ng-model="objTranslationItem.select"> <i></i>
							</label></td>
							<td><a
								href="#/tsAGcustRateRequest/view/{{objTranslationItem.quotationNo}}">
									<span tooltip="{{objTranslationItem.quotationNo}}"
									class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
							</a></td>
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
        <td>{{objTranslationItem.termsofshipment}}</td> 
       <td>
        <span tooltip="{{objTranslationItem.pol}}" class="tool-tip-span">{{objTranslationItem.pol}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.pod}}" class="tool-tip-span">{{objTranslationItem.pod}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.tendershare}}" class="tool-tip-span">{{objTranslationItem.tendershare}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.containerType}}" class="tool-tip-span">{{objTranslationItem.containerType}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.remarks}}" class="tool-tip-span">{{objTranslationItem.remarks}}</span>
       </td>
       <td>{{objTranslationItem.validFrom}}</td>
       <td>{{objTranslationItem.validTill}}</td>
       <td>{{objTranslationItem.custEmailId}}</td>
     <td>{{objTranslationItem.attachedfile}}</td>  
       <td>{{objTranslationItem.custQuotation}}</td>
							<!-- <td>{{objTranslationItem.reqStatus}}</td> -->
							<td><span ng-if="objTranslationItem.autoapprove=='Y'">AUTO
									APPROVE</span> <span ng-if="objTranslationItem.autoapprove!='Y'">{{objTranslationItem.reqStatus}}</span></td>
							<td>{{objTranslationItem.acceptreject}}</td>{{objTranslationItem.active}}
							<td class="td-actions text-center"
								ng-if="objTranslationItem.active=='Y'"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span class="td-actions text-center"
										ng-if="companydetails.id ===objTranslationItem.createdby || objTranslationItem.tradeteam">
										<i class="fa  fa-pencil text-success text"
										ng-if="objTranslationItem.reqStatus.toUpperCase() == 'WAITING' && (objTranslationItem.custQuotation =='' || objTranslationItem.custQuotation ==undefined)"
										data-ng-click="editRowBtn(objTranslationItem.quotationNo)"
										tooltip="Edit Rate"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${add}')">
									<span class="td-actions text-center"
										ng-if="companydetails.id ===objTranslationItem.createdby || objTranslationItem.tradeteam">
										<i class="fa fa-plus-square text-danger-dker text"
										ng-if="objTranslationItem.reqStatus === 'ACCEPTED' && (objTranslationItem.custQuotation =='' || objTranslationItem.custQuotation ==undefined)"
										data-ng-click="addQuotation(objTranslationItem.quotationNo)"
										tooltip="Add Quotation"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${view}')">
									<span class="td-actions text-center"
										ng-if="objTranslationItem.tradeteam"> <i
										class="fa fa-eye text-danger-dker text"
										ng-if="objTranslationItem.reqStatus.toUpperCase() === 'WAITING'"
										data-ng-click="custView(objTranslationItem.quotationNo)"
										tooltip="Customer View"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span
										ng-if="companydetails.id ===objTranslationItem.createdby || objTranslationItem.tradeteam">
										<i class="fa fa-trash-o text-danger-dker text"
										ng-if="objTranslationItem.reqStatus.toUpperCase() === 'WAITING'"
										data-ng-click="deleteRow(objTranslationItem.quotationNo,$index)"
										tooltip="Delete"></i>
									</span>
									</security:authorize>
<%-- 								 <security:authorize access="hasRole('${form_code}_${modify}')"> --%>
<!-- 									<span data-toggle="tooltip" title="Save As" class="text-right" -->
<!-- 										style="margin-left: 10px;"> <i -->
<!-- 										class="fa fa-floppy-o text-info-dker text" -->
<!-- 										data-ng-click="copyRow(objTranslationItem.quotationNo)"></i> -->
<!-- 									</span> -->
<%-- 								</security:authorize> --%>
                            </td>
							<td class="td-actions text-center"
								ng-if="objTranslationItem.active=='N'"></td>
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


<script type="text/ng-template" id="transcustratereqbulkMail">

<div class="modal-header">Bulk Mail</div>
<div class="row">
 <div class="col-lg-12">
<div class="col-lg-3">
<b>Email</b>
</div>
  <div class="col-lg-9">
    
   <input type="text" class="form-control " name="excelfile" ng-model="emailaddress"/>
  </div>
 </div> 
</div>
<div class="modal-footer"> 
 <button class="btn btn-info" type="button" ng-click="bulkMail(emailaddress)">Send</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
