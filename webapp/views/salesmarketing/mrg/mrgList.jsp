<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">

	<div class="panel panel-default panel-default-list" st-persist="mrgListTable"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%-- <%@include file="/views/templates/panel-header.jsp"%> --%>
		<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authorize access="hasRole('F6192_${add}')" var="isAdd" />
<security:authorize access="hasRole('F6192_${delete}')" var="isDelete" />
<security:authorize access="hasRole('F6192_${upload}')" var="isUpload" />
<security:authorize access="hasRole('F6192_${search}')" var="isSearch" />
<security:authorize access="hasRole('F6192_${export}')" var="isExport" />
<security:authorize access="hasRole('F6192_${mail}')" var="isMail" />
<security:authorize access="hasRole('F6192_${bulkMail}')" var="isBulkMail" />
 <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
 <div class="row  m-n">
  <div class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
   <state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
   <!-- <p>
   <button type="button" class="btn btn-success" data-ng-hide="started" data-ng-click="start()">Start Demo</button>
   <button type="button" class="btn btn-danger" data-ng-show="started" data-ng-click="stop()">Stop Demo</button>
  </p> -->
  </div>
  <div class="col-md-6 text-right padding-right-0">
   <div class="row">
    <div class="col-md-6 p-r-3">
    <!--  <div class="btn btn-sm btn-info">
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
     </button> -->
      <c:if test="${isUpload}">
     <button class="btn btn-sm btn-primary" ng-click="fileUpload()" ng-hide="hideUploadIcon">
      <span class="fa fa-upload"></span>
     </button>
     </c:if>
    <!--  <button class="btn btn-sm btn-dark" ng-click="fileDownload()" ng-show="hideDownloadIcon">
      <span class="fa fa-download"></span>
     </button> -->
      <c:if test="${isAdd}"> 
     <button class="btn btn-sm btn-success"  style ="color: #ffffff;background-color: #1f3113;" ng-click="add()" ng-hide="hideAddIcon">
      <span class="fa fa-plus" data-toggle="tooltip" title="Create new record"></span>
     </button>
     </c:if> 
    <%--   <c:if test="${isBulkMail}"> --%>
    <!--  <button class="btn btn-sm btn-success"   ng-click="bulkMail()" ng-hide="hideAddIcon">
      <span class="fa fa-envelope"> Bulk Mail</span>
     </button> -->
        <%--   </c:if> --%>
      <%-- <c:if test="${isDelete}">
     <button class="btn btn-sm btn-danger" ng-click="deleteSelected()" ng-hide="hideEditIcon">
      <span class="fa fa-trash-o"></span>
     </button>
     </c:if> --%>
    <!--  <button class="btn btn-sm btn-info"   id="exportXl" ng-click="excel()" ng-show = "showExcel">
      <span class="fa fa-file-excel-o"></span>
     </button> -->
    <!--   <button class="btn btn-sm btn-info"   id="exportXl" ng-click="excel1()" ng-show = "showExcel">
      <span class="fa fa-download"></span>
     </button> -->
    </div>
    <div class="col-md-6  p-l-0">
    <%-- ${isSearch} --%>
     <c:choose>
      <c:when test="true">
       <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
      </c:when>
      <c:otherwise>
       <input type="text" disabled="disabled" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
      </c:otherwise>
     </c:choose>
    </div>
   </div>
  </div>
 </div>
</div>
		<!-- <div class="class="col-sm-12 col-md-3 col-lg-3">
		
		 <button class="btn btn-sm btn-success"  style ="color: #ffffff;background-color: #1f3113;" ng-click="add()" ng-hide="hideAddIcon">
      <span class="fa fa-plus" data-toggle="tooltip" title="Create new record"></span>
     </button>

		  
		</div> -->
<form name="userLogForm" method="post" class="form-horizontal" novalidate>
<br>
<br>
    <div class="row pl2pc pr10pc">

      <!--<div class="col-md-4">
      <div class="form-group">
       <label class="col-md-5 control-label">Customer</label>
       <div class="col-md-7">
    <selectivity list="customerDropList" ng-model="mrgBean.customer"
										property="mrgBean.customer" id="customer"
										name="customer" form-name="mrgBeanForm"
										friendly-name="customer"></selectivity>
							
       </div>
      </div> 
     </div>-->
     
   
    <div class="col-md-4">
   <div class="form-group">
												<label class="col-md-5 control-label">Region
											 
												</label>
												<div class="col-md-7">
												 <selectivity  list="regionList"
												  property="mrgBean.region" 
												  ng-model="mrgBean.region" 
												  id="region"  
												  name="region" 
												  form-name = "payrollgenertaionForm" ></selectivity>
												</div>
												<div class="col-md-5">
        	</div></div>
   </div>
   <div class="col-md-4">
   <div class="form-group">
												<label class="col-md-5 control-label">Country
											 
												</label>
												<div class="col-md-7">
												 <selectivity  list="countryList"
												  property="mrgBean.country" 
												  ng-model="mrgBean.country" 
												  id="country"  
												  name="country" 
												  form-name = "payrollgenertaionForm" ></selectivity>
												</div>
												<div class="col-md-5">
        	</div></div>
   </div>
     <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-5 control-label">POL</label>
       <div class="col-md-7">
       	<selectivity list="polList"
										property="mrgBean.pol" id="pol" ng-model="mrgBean.pol"
										name="pol" form-name="mrgBeanForm"
										friendly-name="pol"></selectivity>
       </div>
      </div>
     </div>
     
     <div class="col-md-4">   
          <!--   <div class="form-group">
       <label class="col-md-5 control-label">POD</label>
       <div class="col-md-7">
       	<selectivity list="portList"
										property="mrgBean.pod" id="pod" ng-model="mrgBean.pod"
										name="pod" form-name="mrgBeanForm"
										friendly-name="pod"></selectivity>
       </div>
      </div> -->
     </div>
     <div class="col-md-4">   
            <div class="form-group">
       <label class="col-md-5 control-label">POD</label>
       <div class="col-md-7">
       	<selectivity list="portList"
										property="mrgBean.pod" id="pod" ng-model="mrgBean.pod"
										name="pod" form-name="mrgBeanForm"
										friendly-name="pod"></selectivity>
       </div>
      </div>
     </div>
     <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-5 control-label">Valid From </label>
       <div class="col-md-7">
       <ng-bs3-datepicker
									    data-ng-model="mrgBean.fromDate" 
										id="fromdate" name="fromdate"
										friendly-name="fromdate" />
       </div>
      </div>
     </div>
     <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-5 control-label">Valid To </label>
       <div class="col-md-7">
       <ng-bs3-datepicker
									    data-ng-model="mrgBean.toDate" 
										id="todate" name="todate"
										friendly-name="todate" />
       </div>
      </div>
     </div>
    </div>
     
    
    <!-- /row -->
    <div class="form-actions text-center">
     <div class="row ">
     
      <div class="col-md-offset-3 col-md-5">
    
       
       <button class="btn btn-success" type="button" ng-click="getlist(mrgBean)">
        <i class="fa fa-search"></i>
        Search
       </button>
          <button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
			</button>
			<security:authorize access="hasRole('F6192_${upload}')">
				<button class="btn btn-success" type="button" ng-click="fileUpload()">
        <i class="fa fa-upload"></i>
        Import
       </button>
       </security:authorize>
       
       <security:authorize access="hasRole('F6192_${upload}')">
				<button class="btn btn-info" type="button" ng-click="validity()">
        <i class="fa fa-save"></i>
       Bulk Modify Validity
       </button>
       </security:authorize>
       			<%-- <security:authorize access="hasRole('F6192_${add}')">
       <button class="btn btn-warning" type="button"
										data-ng-click="copyMRG();">
										<i class="fa fa-files-o"></i> Copy MRG
									</button>
			</security:authorize> --%>
       <!-- <button class="btn btn-success" type="button" ng-click="getlist(mrgBean)">
        <i class="fa fa-file-excel-o"></i>
        PDF Export
       </button> -->
       <security:authorize access="hasRole('F6192_${export}')">
       <button class="btn btn-primary" ng-click="exportPDF(mrgBean)" type="button">
										<i class="fa fa-file-excel-o"> </i> Export PDF<a
											id="sailingsch" stype="display:none"
											href="filePath/Freight Rates.pdf"
											download="Freight Rates.pdf"></a>
									</button> 
									</security:authorize>
									  <security:authorize access="hasRole('F6192_${export}')">
									<button class="btn btn-primary" ng-click="exportExcel(mrgBean)"  type="button">
										<i class="fa fa-file-excel-o"> </i> Export Excel<a
											id="mrgdtl" style="display:none"
											href="filePath/Freight Rates.xls"
											download="Freight Rates.xls"></a>
									</button>	
									</security:authorize>
									  <security:authorize access="hasRole('F6192_${export}')">
									<button class="btn btn-primary" data-ng-click="sendMailwithPDF(mrgBean)"  type="button">
										<i class="fa fa-envelope "> </i>Send Mail <!-- <a
											id="sailingsch" stype="display:none"
											href="filePath/MRG.pdf"
											download="MRG.pdf"></a> -->
									</button>	
									</security:authorize>
									  <security:authorize access="hasRole('F6192_${add}')">
									<button class="btn btn-primary"ng-click="importLog()" type="button" style="background-color: orange;">
										<i class="fa fa-expand "> </i>File Import History 
									</button>	
									</security:authorize>	
												     
      </div>
        
     </div>
     
    </div>
   </form>
   <br>
      <legend>Review Details</legend>
   <div class="row pl2pc pr10pc">


         <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label">Region</label>
       <div class="col-md-7">
      	<selectivity list="regionlist" property="mrgBean.region" id="region"
										ng-model="mrgBean.region" name="region" form-name="localForm"
										validation="required" friendly-name="From Port"></selectivity>
       </div>
      </div>
     </div> 
       <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label">Port</label>
       <div class="col-md-7">
      		<selectivity list="portlist" property="mrgBean.port" id="port"
										ng-model="mrgBean.port" validation="required" name="port"
										form-name="localForm" friendly-name="Port"></selectivity>
       </div>
      </div>
     </div> 
     <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label">Agent</label>
       <div class="col-md-7">
     
									<selectivity list="agentList" property="mrgBean.agent" id="agent"
										ng-model="mrgBean.agent" name="agent" form-name="localForm"
										validation="required" friendly-name="agent"></selectivity>
       </div>
      </div>
     </div>
    
    
     
        <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label"></label>
       <div class="col-md-5">
     <%--    <security:authorize access="hasRole('${form_code}_${add}')">
       <button class="btn btn-primary" type="button" 
								class="btn btn-success"
								ng-click="save(local)">
								<i class="fa fa-save"></i> Refresh

							</button>
							</security:authorize> --%>
							
       <security:authorize access="hasRole('F6192_${add}')">
       <button class="btn btn-success" type="button" 
								class="btn btn-success"
								ng-click="reviewlog(mrgBean)">
								<i class="fa fa-save"></i> Review Logs

							</button>
							</security:authorize>
								 <security:authorize access="hasRole('F6192_${add}')">
       <button style="
    margin-left: 126%;
    margin-top: -58%;
" class="btn btn-primary" type="button" 
								class="btn btn-success"
								ng-click="unreviewlog(mrgBean)"                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   )">
								<i class="fa fa-save"></i>Un Reviewed Logs

							</button>
							</security:authorize>
							</div>
						
      </div>
     </div>
   <%--    <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label"></label>
       <div class="col-md-7">
       <security:authorize access="hasRole('${form_code}_${add}')">
       <button class="btn btn-primary" type="button" 
								class="btn btn-success"
								ng-click="Reviewlog(local)">
								<i class="fa fa-save"></i> Review Logs

							</button>
							</security:authorize>
       </div>
      </div>
     </div> --%>
    
    
      <br>
      
     </div>
   <br><br>
   <div class="panel-body float-left padding-0" style="width: 100%;" ng-if="review">
			<div class="table-responsive" style="border: 1px solid #CCC;">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead style="background-color: #e2e2e2;">
						<tr>
							<th class="borderclass" st-sort="lcNo" rowspan="2">MRG No</th>
							<!-- 	<th class="sorting width_30" st-sort="agent">Account Head</th> -->
							<th class="borderclass" st-sort="agent" rowspan="2">Review Cut-off Date</th>
							
							<th class="borderclass" st-sort="port" rowspan="2">FLO / POL</th>
							<th class="borderclass" st-sort="port" rowspan="2">Terminal</th>
							<th class="borderclass" st-sort="toDate" colspan="6">LINER REVIEW DETAILS</th>
<!-- 							<th class="borderclass" st-sort="toDate" colspan="8">LINER REVIEW</th>
 -->						
						</tr>
							<tr>
					
				
				
					<th class="borderclass">Person-1</th>	
					<th  class="borderclass" >Review Date 1</th>
					
					<th   class="borderclass" >Person-2</th>
					<th  class="borderclass" >Review Date 2</th>
					<th  class="borderclass" >Status</th>
					<th  class="borderclass" >Revisions Made</th>
					
					
				<!-- 	
					<th   class="borderclass" >Performance Exe</th>
					<th  class="borderclass" >Date</th>
					<th  class="borderclass" >Status</th>
					<th  class="borderclass" >Revisions Made</th>
					
						 -->
					
					
				</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in displayedCollection">
                           <td class="borderclass"><a ng-click="viewRow(item.mrgNo)">
		                   <span tooltip="{{item.mrgNo}}" class="tool-tip-span font-blue">{{item.mrgNo}}</span>
		                   </a>
                           </td>
							
							<td class="borderclass"></td>
							
							<td class="borderclass">{{item.polterminal}}</td>
							<td class="borderclass">{{item.floperson1}}</td>
							<td class="borderclass">{{item.reviewdateflo}}</td>
							
							<td class="borderclass">{{item.floperson2}}</td>
							<td class="borderclass">{{item.reviewdateflo}}</td>
							
							<td class="borderclass">{{item.agentperson1}}</td>
							<td class="borderclass">{{item.agentperson2}}</td>
							<td class="borderclass">{{item.agentreviewdate}}</td>							
                            <td class="borderclass"></td>
							<td class="borderclass"></td>
							
						<!-- 	<td class="borderclass"></td>
							<td class="borderclass"></td>
							<td class="borderclass"></td>
							<td class="borderclass"></td> -->
						
						</tr>
					</tbody>

				</table>
			</div>
			<footer class="panel-footer panel-footer-list" style="padding: 0px;">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		
   <br><br>
		<div class="panel-body float-left padding-0" style="width: 100%;" ng-if="!review" >
			<div class="table-responsive ">

				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead>
						<tr>
						<th class="width_1"><label class="i-checks m-b-none">
											<input type="checkbox" ng-model = "mrgBean.checkAll" name="post[]" 
											ng_click = "checkAll()"> <i></i> 
									</label></th>
							<!-- <th class="sorting width_20 text-center" st-sort="customer">Customer</th> -->
							<th class="sorting width_15 text-center" st-sort="fromDate">MRG No.</th>
							<th class="sorting width_15 text-center" st-sort="fromDate">From Date</th>
							<th class="sorting width_15 text-center" st-sort="toDate">To Date</th>
							<th class="sorting width_13 text-center" st-sort="origin">Origin</th>
							<th class="sorting width_13 text-center" st-sort="pol">POL</th>
							<th class="sorting width_13 text-center" st-sort="pod">POD</th>
							<th class="sorting width_11 text-center">Actions</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="row in displayedCollection">
							<!-- <td class="sorting">{{row.customer}}</td> -->
			<td class=""><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="row.select" name="idselect"
											> <i></i>
									</label></td>
<td class=""><a ng-click="view(row.mrgHdrNo)">
							 <security:authorize access="true"> 
		             <span tooltip="{{row.mrgHdrNo}}" class="tool-tip-span font-blue">{{row.mrgHdrNo}}</span>
		         </security:authorize> 
		         </a></td>				
							
							<!-- <td class="sorting" style="color: blue;" data-ng-click="view(row.mrgHdrNo)">{{row.mrgHdrNo}}</td> -->
							<td class="sorting">{{row.fromDate}}</td>
							<td class="sorting">{{row.toDate}}</td>
							<td class="sorting">{{row.origin}}</td>
							<td class="sorting">{{row.pol}}</td>
							<td class="sorting">{{row.pod}}</td>
							<td class=" td-actions text-center"><%-- <security:authorize
									access="hasRole('${form_code}_${modify}')"> --%>
									<security:authorize access="hasRole('F6192_${modify}')">
									<span > <i class="fa fa-pencil text-success text"
										data-ng-click="editRow(row.mrgHdrNo)"></i>
									</span>
									</security:authorize>
									<security:authorize access="hasRole('F6192_${modify}')">
<%-- 								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
 --%>									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(row.mrgHdrNo)"></i>
									</span>
									</security:authorize>
									<security:authorize access="hasRole('F6192_${view}')">
									<span> <i class="fa fa-eye text-success text"
										data-ng-click="view(row.mrgHdrNo)"></i>
									</span>
									</security:authorize>
									<security:authorize access="hasRole('F6192_${bulkMail}')">
									<span > <i  class="fa fa-envelope red" 
					              	data-toggle="tooltip" title="Send Mail" data-ng-click="sendMail(row.mrgHdrNo)"></i>
									</span>
									</security:authorize>
									<security:authorize access="hasRole('F6192_${modify}')">
									<span > <i class="fa fa-files-o"
					              	data-toggle="tooltip" title="Copy MRG" data-ng-click="copyMRG(row)"></i>
									</span>
									</security:authorize>
									<!-- <span data-ng-click="exportPDFnew(mrgBean,row.mrgHdrNo)"> <i class="fa  fa-download text-success text" title="pdf download"> </i> <a
											id="sailingsch" stype="display:none"
											href="filePath/MRG.pdf"
											download="MRG.pdf"></a>
									</span> -->
								<%-- </security:authorize> --%>
							</td>
						</tr>
					</tbody>

				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
						</div>
					</div>
				</div>
		<!-- end widget content -->
	</div>
	<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
						</div>
					</div>
				</div>
</div>
<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
	<a class="btn btn-success" href="/assets/docs/MRG_IMPORT_FORMAT.xlsx" class="control-label">Download sample excel file</a>	
   <button class="btn btn-info" type="button" ng-click="uploadMRG()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>