<script type="text/javascript">
    $(document).ready(function() {
        $(".mnthYear").datepicker({
            dateFormat : 'MM yy',
            changeMonth : true,
            changeYear : true,
            showButtonPanel : true,

            onClose : function(dateText, inst) {
                var month = $("#ui-datepicker-div .ui-datepicker-month :selected").val();
                var year = $("#ui-datepicker-div .ui-datepicker-year :selected").val();
                $(this).val($.datepicker.formatDate('MM yy', new Date(year, month, 1)));
            }
        });

        $(".mnthYear").focus(function() {
            $(".ui-datepicker-calendar").hide();
            $("#ui-datepicker-div").position({
                my : "center top",
                at : "center bottom",
                of : $(this)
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
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Ops Reports</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Off
						Hire Report</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="OffHireForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="offHire.vesselId"
										id="vessel_code" ng-model="offHire.vesselId"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label"> Month & Year</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="mnthYear">
										<input type="text" class="form-control input-sm"
											name="mnthYears" id="mnthYears" ng-model="offHire.mnthYears"
											placeholder='mm/yyyy'
											ng-change="offHire.fromDate='';offHire.toDate=''" /> <span
											class="input-group-addon add-on"><span
											class="glyphicon glyphicon-calendar"></span></span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="offHire.voyageCode"
										id="voyage_code" ng-model="offHire.voyageCode"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-5">From
									Date </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="offHire.fromDate"
										date-format="DD/MM/YYYY" id="sch_start_date"
										ng-change="offHire.mnthYears=''" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Sector</label>
								<div class="col-md-7">
									<selectivity list="sectorList" property="offHire.sectorCode"
										id="sector_code" ng-model="offHire.sectorCode"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-5">To
									Date </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="offHire.toDate"
										date-format="DD/MM/YYYY" id="sch_start_date"
										ng-change="offHire.mnthYears=''" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Stop Between
									Voyage</label>
								<div class="col-md-7">
									<selectivity list="stopBetweenList"
										property="offHire.stopVoyageFlag"
										ng-model="offHire.stopVoyageFlag" id="stopVoyageFlag"
										name="stopVoyageFlag" friendly-name="stopVoyageFlag"
										form-name="OffHireForm"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="center">
					<div class="col-md-12" style="margin-top:25px;margin-left : 650px;">
						<a id="OffhireExport" style="display: none"
							href="filePath/OffhireExportedList.xls"
							download="OffhireExportedList.xls"></a>
						<security:authorize access="hasRole('${form_code}_${approve}')">
							<button class="btn btn-primary" type="button"
								data-ng-click="exportOffHireExcel(offHire)">
								<i class="fa">Export Excel</i>
							</button>
						</security:authorize>
						<button class="btn btn-info" type="button" data-ng-click="reset()">
							<i class="fa fa-undo">Reset</i>
						</button>
					</div>
				</div>
			</form>
		</div>
	</div>
	<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="hireList">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
         <table class="table table-striped b-t b-light table-hover dataTable no-footer">
          <thead class="dataTables-Main-Head">
           <tr>
            <th class="width_1">
             <!-- <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]">
              <i></i>
             </label> -->
            </th>
            <th class="sorting width_5"  st-sort="offHireId">Off Hire No</th>
            <th class="sorting width_15" st-sort="vesselName">Vessel Name</th>
            <th class="sorting width_15" st-sort="voyageId">Voyage</th>
            <th class="sorting width_5"  st-sort="portId">Port Of Call</th>
            <th class="sorting width_10" st-sort="fromPort">Steaming From</th>
            <th class="sorting width_10" st-sort="toPort">Steaming To</th>
            <th class="sorting width_10" st-sort="offHireFrom1">Off Hire (From)</th>
            <th class="sorting width_10" st-sort="offHireTo1">Off Hire (To)</th>
            <th class="text-center  width_5" >Action</th>
           </tr>
          </thead>
          <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objHireItem in displayedCollection" >
            <td class="width_1">
             <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]">
              <i></i>
             </label>
            </td>
            <td class="sorting width_5">
            <a href="" ng-click="viewRow(objHireItem,$index)"><u>{{objHireItem.offHireId}}</u></a>
            </td>
            <td class="sorting width_15">{{objHireItem.vesselName}}</td>
            <td class="sorting width_15">{{objHireItem.voyageId}}</td>
            <td class="sorting width_5">{{objHireItem.portId}}</td>
            <td class="sorting width_10">{{objHireItem.fromPort}}</td>
            <td class="sorting width_10">{{objHireItem.toPort}}</td>
            <td class="sorting width_10">{{objHireItem.offHireFrom}}</td>
            <td class="sorting width_10">{{objHireItem.offHireTo}}</td>
            <td class="td-actions text-center width_5" >
           <security:authorize access="hasRole('${form_code}_${modify}')">
             <span>
              <i class="fa  fa-pencil text-success text" data-ng-click="editOffHire(objHireItem,$index)"></i>
             </span>
             </security:authorize>
             <security:authorize access="hasRole('${form_code}_${delete}')">
             <span>
              <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteoffHire(objHireItem.offHireId,$index)"></i>
             </span>
             </security:authorize>
            </td>
           </tr>
          </tbody>
         </table>
        </div>
        <a id="OffhireExport" stype="display:none"
		href="filePath/OffhireExportedList.xls"
		download="OffhireExportedList.xls"></a>	
   <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  <!-- end widget content -->
 </div>
</div>