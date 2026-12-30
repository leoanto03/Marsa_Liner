<script type="text/javascript">
$(document).ready(function()
{   
    $(".mnthYear").datepicker({
        dateFormat: 'MM yy',
        changeMonth: true,
        changeYear: true,
        showButtonPanel: true,

        onClose: function(dateText, inst) {
            var month = $("#ui-datepicker-div .ui-datepicker-month :selected").val();
            var year = $("#ui-datepicker-div .ui-datepicker-year :selected").val();
            $(this).val($.datepicker.formatDate('MM yy', new Date(year, month, 1)));
        }
    });

    $(".mnthYear").focus(function () {
        $(".ui-datepicker-calendar").hide();
        $("#ui-datepicker-div").position({
            my: "center top",
            at: "center bottom",
            of: $(this)
        });
    });
});
</script>
<style>
.ui-datepicker-calendar {
    display: none;
 }
</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  
   <form class="form-horizontal" name="competitorPerformanceForm">
   <div class="row m-t-sm">
    <div class="col-sm-12 col-md-12 col-lg-12" style="border:0px solid Red">
    <div class="panel-body">
      <div class=" col-md-6 ">
     
     
	       
	   <!--   <div class="form-group">
        <label class="col-md-4 control-label">   Month & Year : </label>
        <div class="col-md-6">
		<div class="input-group input-append date"	id="mnthYear">
		<input type="text" class="form-control input-sm" name="mnthYears" id="mnthYears" ng-model="competitorPerformance.mnthYears" placeholder='mm/yyyy' />
		<span class="input-group-addon add-on"><span class="glyphicon glyphicon-calendar"></span></span> </div>
		</div>
       </div>   -->

							<div class="form-group">
								<label class="col-md-4 control-label">From Month & Year</label>
								<div class="col-md-3">
									<select class="form-control input-sm"
										ng-model="competitorPerformance.fromYear"
										ng-options="yr.id as yr.text for yr in finYearList"
										name="fromYear" friendly-name="From Year"
										validation="required">
										<option value="">Select</option>
									</select>
								</div>
								<div class="col-md-3">
									<select class="form-control input-sm"
										ng-model="competitorPerformance.fromMonth"
										ng-options="yr.id as yr.text for yr in finMonthList"
										name="fromMonth" friendly-name="From Month"
										validation="required">
										<option value="">Select</option>
									</select>
								</div>
							</div>
							
							
			<div class="form-group">
        <label class="col-md-4 control-label"> Voyage </label>
        <div class="col-md-6">	<selectivity list="voyageList" property="competitorPerformance.voyage" id="voyage" ></selectivity>
        </div>
     </div>
	   
	    <div class="form-group">
        <label class="col-md-4 control-label"> Pod </label>
        <div class="col-md-6">	<selectivity list="podList" property="competitorPerformance.pod" id="pod" ></selectivity>
        </div>
     </div>				


		 <div class="form-group">
        <label class="col-md-4 control-label"> Slot </label>
        <div class="col-md-6">	<selectivity list="slotList" property="competitorPerformance.slot" id="slot" ></selectivity>
        </div>
     </div>
	   
	     
      </div>
      
     		  
     <div class=" col-md-6 " >
     
     	<div class="form-group">
		<label class="col-md-3 control-label">To Month & Year</label>
		<div class="col-md-3">
			<select class="form-control input-sm"
				ng-model="competitorPerformance.toYear"
				ng-options="yr.id as yr.text for yr in finYearList"
				name="toYear" friendly-name="To Year"
				validation="required">
				<option value="">Select</option>
			</select>
		</div>
		<div class="col-md-3">
			<select class="form-control input-sm"
				ng-model="competitorPerformance.toMonth"
				ng-options="yr.id as yr.text for yr in finMonthList"
				name="toMonth" friendly-name="To Month"
				validation="required">
				<option value="">Select</option>
			</select>
		</div>
	</div>
     
     					<div class="form-group">
        <label class="col-md-3 control-label" for="month"> Pol </label>
        <div class="col-md-6">	<selectivity list="polList" property="competitorPerformance.pol" id="pol" ></selectivity>
        </div>
     </div>
     
       <div class="form-group">
        <label class="col-md-3 control-label"> Mlo </label>
        <div class="col-md-6">	<selectivity list="mloList" property="competitorPerformance.mlo" id="mlo" ></selectivity>
        </div>
     </div>
     
	   
	   
	   
	     
      </div>
						<div class="LoadingIndicator" style="display: none;">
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
									</div>
									<div class="cg-busy-default-text ng-binding">Loading...</div>
								</div>
							</div>
						</div>
					</div>
    </div>
  
   <div class="col-sm-12  m-b-sm">
      <security:authorize access="hasRole('${form_code}_${upload}')"><button type="button" class="btn btn-primary btn-sm" ng-click="openFileModal('0')" >COK/MUN/NHS File Upload</button></security:authorize>
      <security:authorize access="hasRole('${form_code}_${upload}')"> <button type="button" class="btn btn-primary btn-sm" ng-click="openFileModal('1')">KHI File Upload</button></security:authorize>
      <security:authorize access="hasRole('${form_code}_${upload}')"> <button type="button" class="btn btn-primary btn-sm" ng-click="openFileModal('2')">Market statistics File Upload</button></security:authorize>
      <security:authorize access="hasRole('${form_code}_${upload}')"><button type="button" class="btn btn-primary btn-sm" ng-click="openFileModal('4')">COASTAL File Upload</button></security:authorize>
      <security:authorize access="hasRole('${form_code}_${upload}')"><button type="button" class="btn btn-primary btn-sm" ng-click="openFileModal('3')">Vessel /Voyage File Upload</button></security:authorize>
      <security:authorize access="hasRole('${form_code}_${upload}')"><button type="button" class="btn btn-primary btn-sm" ng-click="openFileModal('5')">JAL - KHI & JUBAIL - JAL </button></security:authorize>
      <security:authorize access="hasRole('${form_code}_${upload}')"><button type="button" class="btn btn-primary btn-sm" ng-click="openFileModal('6')">KHI - JAL</button></security:authorize>
      <security:authorize access="hasRole('${form_code}_${upload}')"><button type="button" class="btn btn-primary btn-sm" ng-click="openFileModal('7')">GALEX SERVICE </button></security:authorize>
      <security:authorize access="hasRole('${form_code}_${upload}')"><button type="button" class="btn btn-primary btn-sm" ng-click="openFileModal('8')">MILAHA SERVICE</button></security:authorize>
        <security:authorize access="hasRole('${form_code}_${upload}')"><button type="button" class="btn btn-primary btn-sm" ng-click="openFileModal('9')">IMPORT /EXPORT(KAT) </button></security:authorize>
      <security:authorize access="hasRole('${form_code}_${upload}')"><button type="button" class="btn btn-primary btn-sm" ng-click="openFileModal('10')">IMPORT /EXPORT(KPT)</button></security:authorize>
      <security:authorize access="hasRole('${form_code}_${upload}')"><button type="button" class="btn btn-primary btn-sm" ng-click="openFileModal('11')" >Common Upload</button></security:authorize>
            
      <a id="tbPdfExport" stype="display:none" href="assets/docs/Sample_Competitor_Perf_Upload_File.xlsx" download="Sample_Competitor_Perf_Upload_File.xlsx"></a> 
      <a id="tbPdfExport1" stype="display:none" href="assets/docs/SampleCompPerfUploadFileFormat1.xlsx" download="SampleCompPerfUploadFileFormat1.xlsx"></a> 
      <a id="tbPdfExport2" stype="display:none" href="assets/docs/SampleCompPerfUploadFileFormat2.xlsx" download="SampleCompPerfUploadFileFormat2.xlsx"></a> 
      <a id="tbPdfExport3" stype="display:none" href="assets/docs/SampleCompPerfUploadFileFormat3.xlsx" download="SampleCompPerfUploadFileFormat3.xlsx"></a> 
      <a id="tbPdfExport4" stype="display:none" href="assets/docs/coastal.xlsx" download="coastal.xlsx"></a> 
	  <a id="tbPdfExport5" stype="display:none" href="assets/docs/JAL-KHI&JUBAIL-JAL.xlsx" download="JAL-KHI&JUBAIL-JAL.xlsx"></a> 
      <a id="tbPdfExport6" stype="display:none" href="assets/docs/KHI - JAL.xlsx" download="KHI - JAL.xlsx"></a> 
      <a id="tbPdfExport7" stype="display:none" href="assets/docs/GALEX SERVICE.XLSX" download="GALEX SERVICE.XLSX"></a> 
      <a id="tbPdfExport8" stype="display:none" href="assets/docs/MILAHA SERVICE.XLSX" download="MILAHA SERVICE.XLSX"></a> 
       <a id="tbPdfExport9" stype="display:none" href="assets/tempdoc/kct.xls" download="kct.xls"></a> 
      <a id="tbPdfExport10" stype="display:none" href="assets/tempdoc/kpt.xls" download="kpt.xls"></a> 
      <a id="tbPdfExport11" stype="display:none" href="assets/docs/commonPerfRpt.xlsx" download="commonPerfRpt.xls"></a> 

<%-- <security:authorize access="hasRole('${form_code}_${export}')">
	   <button id="exportXl" type="button" class="btn btn-primary btn-sm" ng-click="exportData()">Export To Excel</button></security:authorize>--%>
	   <security:authorize access="hasRole('${form_code}_${export}')"> 
	    <button id="exportXl" type="button" class="btn btn-primary btn-sm" ng-click="flsExportData()">FLS Export </button>
	       <button id="exportXl1" type="button" class="btn btn-primary btn-sm" ng-click="newExportData()"> Export </button>
	    </security:authorize>
	    <security:authorize access="hasRole('${form_code}_${delete}')">
	     <button type="button" class="btn btn-primary btn-danger" ng-click="deleteRecords(competitorPerformance)">Delete</button> </security:authorize>

  </div>
   </div>
   </form>
  
  <div class="panel-body padding-0">
   <div class="table-responsive ">
   <table class="table table-striped b-t b-light table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <!-- <th class="width_1">
         <label class="i-checks m-b-none">
          <input type="checkbox" name="post[]">
          <i></i>
         </label>
        </th> -->
        <th class="sorting" st-sort="mmrId">MMR_ID</th>
       <th class="sorting" st-sort="mloName">Customer</th>
       <th class="sorting" st-sort="pol">POL</th>
       <th class="sorting" st-sort="pod">POD</th>
       <th class="sorting" st-sort="mmrMonth">MONTH</th>
        <th class="sorting" st-sort="mmrYear">YEAR</th>
        <th class="sorting" st-sort="etyCumulative">CUM. ETY</th>
        <th class="sorting" st-sort="ldnCumulative">CUM. LDN</th>
        <th class="sorting" st-sort="totalCumulative">CUM. TOTAL</th>
       <th class="text-center">Action</th>
       </tr>
       <tr>
        <!-- <th></th>  -->
        <th>
         <input st-search="mmrId" placeholder="ID" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="mloName" placeholder="MLO" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="pol" placeholder="POL" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="pod" placeholder="POD" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="mmrMonth" placeholder="MONTH" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="mmrYear" placeholder="YEAR" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="etyCumulative" placeholder="ETY CUMULATIVE" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="ldnCumulative" placeholder="LDN CUMULATIVE" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="totalCumulative" placeholder="TOTAL CUMULATIVE" class="input-sm form-control" type="search" />
        </th>
        <th></th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objCompetitorPerfItem in displayedCollection">
        <!-- <td class="width_1">
         <label class="i-checks m-b-none">
          <input type="checkbox" name="post[]">
          <i></i>
         </label>
        </td> -->
        
        <td class="sorting width_10"><a href="#/competitorPerformance/view/{{objCompetitorPerfItem.mmrId}}">{{objCompetitorPerfItem.mmrId}}</a></td>
        <td class="sorting width_10">{{objCompetitorPerfItem.mloName}}</td>
        <td class="sorting width_8">{{objCompetitorPerfItem.pol}}</td>
        <td class="sorting width_8">{{objCompetitorPerfItem.pod}}</td>
        <td class="sorting width_9">{{objCompetitorPerfItem.mmrMonth}}</td>
        <td class="sorting width_9">{{objCompetitorPerfItem.mmrYear}}</td>
        <td class="sorting width_12">{{objCompetitorPerfItem.etyCumulative}}</td>
        <td class="sorting width_12">{{objCompetitorPerfItem.ldnCumulative}}</td>
        <td class="sorting width_10">{{objCompetitorPerfItem.totalCumulative}}</td>
        <td class="td-actions text-center width_8">
        
         <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objCompetitorPerfItem.mmrId,$index)"></i>
         </span>
         </security:authorize>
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

 <script type="text/ng-template" id="fileupload">

<div class="modal-header"> File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12" id="fileUpload">
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadCompetitorFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a ng-click="downloadFile()">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadCompetitorFileUpload(competitorPerformance)">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
 <script type="text/ng-template" id="uploadFailAlertModalCpr">
<div class="row"> 
 <div class="col-lg-12">
<br><br>
<div><span class="padding-left-30" style="color: red;"> Failed! {{uploadFailAlertModalMsgCpr}}</span></div><br>
</div>
</div>
<div class="modal-footer">
    <button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</script>
<script type="text/ng-template" id="uploadAlertModalCpr">
<div class="row"> 
 <div class="col-lg-12">
<br><br>
<div><span class="padding-left-30" style="color: green;">Successful! {{uploadFailAlertModalMsgCpr}}</span></div><br>
</div>
</div>
<div class="modal-footer">
    <button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</script>