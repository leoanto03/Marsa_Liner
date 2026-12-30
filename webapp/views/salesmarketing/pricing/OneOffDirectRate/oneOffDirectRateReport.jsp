<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<div>
										<selectivity list="mloList" property="oneOffRep.mlo"
											id="mloshortname_id"></selectivity>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text">Valid
									From </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="oneOffRep.fromDate"
										id="fromDate" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text">Valid
									Till </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="oneOffRep.toDate"
										id="fromDate" />
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="oneOffRep.vesselId"
										id="vesselId"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<div class="input-group">
										<selectivity list="pollist" property="oneOffRep.pol"
											id="pol_id"></selectivity>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="oneOffRep.voyageNo"
										id="voyageNo"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-6">
									<div class="input-group">
										<selectivity list="podlist" property="oneOffRep.pod"
											id="pod_id"></selectivity>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="row text-center">
					<div class="row">
						<div class="col-md-15 ">
<%-- 							<security:authorize access="hasRole('${form_code}_${export}')"> --%>
								<button class="btn btn-success" type="button"
									ng-click="excelexport(oneOffRep)">
									<i class="fa fa-upload"></i> Excel Export
								</button>
								<a id="oneoffinvexcrpt" href="filePath/OneOffRateReport.xlsx"
									download="OneOffRateReport.xlsx"></a>
<%-- 							</security:authorize> --%>
							<button class="btn btn-info" type="reset" id="reset"
								data-ng-click="resetAll()">
								<i class="fa fa-undo"></i> Reset
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
 <div  class="LoadingIndicator" style="display:none;">
  <div id="loading-bar-spinner">
  <div class="cg-busy-default-sign">
  <div class="cg-busy-default-spinner">
  <div class="bar1"></div>
  <div class="bar2"></div>
  <div class="bar3"></div>
  <div class="bar4"></div>
  <div class="bar5"></div>
  <div class="bar6"></div>
  <div class="bar7"></div>
  <div class="bar8"></div>
  <div class="bar9"></div>
  <div class="bar10"></div>
  <div class="bar11"></div>
  <div class="bar12"></div>
  </div><div class="cg-busy-default-text ng-binding">Loading...</div></div></div>
  </div>
<!-- <div class="wrapper-md"> -->
<!--  <div class="panel panel-default panel-default-form"> -->
<!--   <div class="panel-heading panel-heading-form font-bold"> -->
<!--    <ol class="breadcrumb padding-left-0"> -->
<!--     <li> -->
<!--      <a>Quotation List</a> -->
<!--     </li> -->
<!--    </ol> -->
<!--   </div> -->
<!--   <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection"> -->
<!--    <div class="table-responsive "> -->
<!--     <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info"> -->
<!--      <thead class="dataTables-Main-Head"> -->
<!--       <tr role="row"> -->
<!--         <th class="width_1"> -->
<!--         <label class="i-checks m-b-none"> -->
<!--          <input type="checkbox" name="post[]" ng-click="multiSelect(displayedCollection)"> -->
<!--          <i></i> -->
<!--         </label> -->
<!--        </th> -->
<!--        <th class="sorting width_5" st-sort="quotationNo">Quot #</th> -->
<!--        <th class="sorting width_10" st-sort="quotatondt">Quot Date</th> -->
<!--               <th class="sorting width_12" st-sort="quotatonType">Quotaton Type</th> -->

<!--        <th class="sorting width_18" st-sort="mloName">Customer</th> -->
<!--         <th class="sorting width_18" st-sort="mloName">Customer Category</th> -->
<!--              <th class="sorting width_18" st-sort="payername">Payer</th> -->
<!--        <th class="sorting width_5" st-sort="termsofshipment">Shipment</th> -->
<!--        <th class="sorting width_5" st-sort="sector">Service</th> -->
<!--        <th class="sorting width_5" st-sort="sector">Service Hub</th>        -->
<!--        <th class="sorting width_5" st-sort="pol">POL</th> -->
<!--        <th class="sorting width_5" st-sort="pod">POD</th> -->
<!--        <th class="sorting width_5" st-sort="tendershare">Tender Share</th> -->
<!--        <th class="sorting width_5" st-sort="containerType">Container Type</th> -->
<!--        <th class="sorting width_20" st-sort="remarks">Remarks</th> -->
<!--        <th class="sorting width_10" st-sort="validFrom">Valid From</th> -->
<!--        <th class="sorting width_5" st-sort="validTill">Valid To</th> -->
<!--      <th class="sorting width_5" st-sort="attachedfile">Attached File</th>           -->


<!--        <th class="width_30">Action</th> -->
<!--       </tr> -->
<!--      </thead> -->
<!--      <tbody class="dataTables-Main-Body"> -->
<!--       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection"> -->
<!--        <td class=""> -->
<!--         <label class="i-checks m-b-none"> -->
<!--          <input type="checkbox"  ng-model="objTranslationItem.select" id="select{{trIndex}}"> -->
<!--          <i></i> -->
<!--         </label> -->
<!--        </td> -->

<!--        <td> -->
<!--         <a  ng-click="view(objTranslationItem.quotationNo)"> -->

<!--         href="#/quotation/view/{{objTranslationItem.quotationNo}}" -->
<!--          <span tooltip="{{objTranslationItem.mloName}}" class="tool-tip-span">{{objTranslationItem.quotationNo}}</span> -->
<!--         </a> -->
<!--        </td> -->
<!--        <td>{{objTranslationItem.quotatondt}}</td> -->
<!--          <td> -->
<!--         <span tooltip="{{objTranslationItem.quotationType}}" class="tool-tip-span">{{objTranslationItem.quotationType}}</span> -->
<!--        </td> -->
<!--        <td> -->
<!--         <span tooltip="{{objTranslationItem.mloName}}" class="tool-tip-span">{{objTranslationItem.mloName}}</span> -->
<!--        </td> -->

<!--        <td> -->
<!--         <span tooltip="{{objTranslationItem.mloCategory}}" class="tool-tip-span">{{objTranslationItem.mloCategory}}</span> -->
<!--        </td> -->

<!--       <td> -->
<!--         <span tooltip="{{objTranslationItem.payername}}" class="tool-tip-span">{{objTranslationItem.payername}}</span> -->
<!--        </td>   -->
<!--         <td>{{objTranslationItem.termsofshipment}}</td> -->
<!--        <td> -->
<!--         <span tooltip="{{objTranslationItem.sector}}" class="tool-tip-span">{{objTranslationItem.sector}}</span> -->
<!--        </td> -->
<!--       <td> -->
<!--         <span tooltip="{{objTranslationItem.sector}}" class="tool-tip-span">{{objTranslationItem.sectorcompany}}</span> -->
<!--        </td>   -->
<!--        <td> -->
<!--         <span tooltip="{{objTranslationItem.pol}}" class="tool-tip-span">{{objTranslationItem.pol}}</span> -->
<!--        </td> -->
<!--        <td> -->
<!--         <span tooltip="{{objTranslationItem.pod}}" class="tool-tip-span">{{objTranslationItem.pod}}</span> -->
<!--        </td> -->
<!--        <td> -->
<!--         <span tooltip="{{objTranslationItem.tendershare}}" class="tool-tip-span">{{objTranslationItem.tendershare}}</span> -->
<!--        </td> -->
<!--        <td> -->
<!--         <span tooltip="{{objTranslationItem.containerType}}" class="tool-tip-span">{{objTranslationItem.containerType}}</span> -->
<!--        </td> -->
<!--        <td> -->
<!--         <span tooltip="{{objTranslationItem.remarks}}" class="tool-tip-span">{{objTranslationItem.remarks}}</span> -->
<!--        </td> -->
<!--        <td>{{objTranslationItem.validFrom}}</td> -->
<!--        <td>{{objTranslationItem.validTill}}</td> -->
<!--      <td>{{objTranslationItem.attachedfile}}</td>   -->
<!--        <td class="td-actions text-center" ng-if="objTranslationItem.activeportpair=='Y'"> -->
<%--         <security:authorize access="hasRole('${form_code}_${modify}')"> --%>
<!--          <span data-toggle="tooltip" title="edit" class="text-right" ng-hide="(objTranslationItem.loginuserlocation=='C0001' -->
<!--           && objTranslationItem.loginempid!='E276' && objTranslationItem.loginempid!='E046' && objTranslationItem.loginempid!='E760' -->
<!--            && objTranslationItem.loginempid!='E1083' && objTranslationItem.quotationType=='TENDER')  -->
<!--           || (objTranslationItem.loginuserlocation=='C0003' && (objTranslationItem.approveby=='Y'  -->
<!--          || objTranslationItem.sectorcompany=='DUBAI')) "> -->

<!--           <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objTranslationItem.quotationNo)" tooltip="Edit"></i> -->
<!--          </span> -->

<!--          <span data-toggle="tooltip" title="Attached Files" class="text-right" ng-hide="objTranslationItem.loginuserlocation=='C0003' && (objTranslationItem.approveby!='Y')">  -->
<!--           <i class="fa fa-paperclip text-success text" data-ng-click="editfileUpload(objTranslationItem.quotationNo)" tooltip="Attached Files"></i> -->
<!--          </span> -->
<%--         </security:authorize> --%>
<%--         <security:authorize access="hasRole('${form_code}_${delete}')"> --%>
<!--          <span data-toggle="tooltip" title="Invalid" class="text-right" style="margin-left: 10px;" ng-hide="objTranslationItem.loginuserlocation=='C0003' &&   -->
<!--          objTranslationItem.sectorcompany=='DUBAI'"> -->
<!--           <i class="fa fa-exclamation-circle text-danger-dker text" data-ng-click="deleteRow(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index)" tooltip="Delete"></i> -->
<!--          </span> -->
<%--         </security:authorize> --%>

<%--          <security:authorize access="hasRole('${form_code}_${modify}')"> --%>
<!--         <span data-toggle="tooltip" title="Save As" class="text-right" style="margin-left: 10px;"> -->
<!--          <i class="fa fa-floppy-o text-info-dker text" data-ng-click="copyRow(objTranslationItem.quotationNo)" ></i> -->
<!--         </span> -->
<%--         </security:authorize> --%>

<%--          <security:authorize access="hasRole('${form_code}_${approve}')"> --%>
<!--         <span data-toggle="tooltip" title="VERIFIED" class="text-right" style="margin-left: 10px;" ng-if="objTranslationItem.verifyflag=='Y'"> -->
<!--          <i class="fa fa-check text-success" data-ng-click="verifiedRow()" ></i> -->
<!--         </span> -->
<!--         <span data-toggle="tooltip" title="NOT VERIFIED" class="text-right" style="margin-left: 10px;" ng-if="objTranslationItem.verifyflag=='N'"> -->
<!--          <i class="fa fa-check red" data-ng-click="verifyRow('Y',objTranslationItem.quotationNo,objTranslationItem)" ></i> -->
<!--         </span> -->
<%--         </security:authorize> --%>
<%--            <security:authorize access="hasRole('${form_code}_${approve}')"> --%>
<!--       	<span ng-if="userID!='E681'" data-toggle="tooltip" title="Mail" class="text-right" style="margin-left: 10px;"> -->
<!--         <i class="icon-envelope red" data-ng-click="sendMail(objTranslationItem.quotationNo)" style="cursor: pointer; color: gray;"></i> -->
<!--         </span> -->
<%--         </security:authorize> --%>
<%--         <security:authorize access="hasRole('${form_code}_${approve}')"> --%>
<!--         <span ng-if="!objTranslationItem.holdrelease"> -->
<!--         <i  class="fa fa-pause"   style="font-size:12px;color:red"  type="button"  ng-click="holdbutton(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index)"></i>  </span> -->
<!--         <span ng-if="objTranslationItem.holdrelease"> -->
<!-- 		<i  class="fa fa-play" type="button" ng-click="relsbutton(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index)"></i>  </span> -->
<%-- 		</security:authorize> --%>
<!--        </td> -->
<!--       </tr> -->
<!--      </tbody> -->
<!--       </table>       -->
<!--    </div> -->
<!--    <div class="row"> -->
<!--  <div class="col-sm-12 col-md-1 col-md-offset-5 padding-right-0"> -->
<%--    <security:authorize access="hasRole('${form_code}_${export}')"> --%>
<!--         <button class="btn btn-success" type="button" ng-click="saveExcel(quotation , displayedCollection)" tooltip="saveExcel"> -->
<!--          <i class="fa fa-upload"></i> Download Valid Quotations  -->
<!--         </button> -->
<%--        </security:authorize> --%>
<!--        </div> -->
<!--        </div> -->
<!--    <footer class="panel-footer"> -->
<%--     	<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%> --%>
<!--    </footer> -->
<!--   </div> -->
<!--  </div> -->
<!-- </div> -->