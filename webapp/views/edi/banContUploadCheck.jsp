<!DOCTYPE html>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<style>
.block {
  display: block;
  width: 100%;
  border: none;
  background-color: #1ea4e459;
  color: white;
  padding: 14px 28px;
  font-size: 19px;
  cursor: pointer;
  text-align: center;
  font-weight: bold;
}

.block:hover {
  background-color: #1ea4e4;
  color: black;
}
</style>
</head>
<body>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
    	<div class="form-body form-horizontal">
			<div class="row m-t-sm">				
				<div class="col-sm-12 col-md-12 col-lg-12">
					<button class="btn btn-primary block" type="button"
						data-ng-click="nextPage();">
						<<< Goto old Upload Format >>>
					</button>
			</div>
			</div>
		</div>
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel <span style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="vesselist" property="ediBean.vessel" name="vessel"
										object="vessel"></selectivity>


								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage <span style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="ediBean.voyage" name="voyage"
										object="voyage"></selectivity>
								</div>

							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL <span style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="voyagePolList"
										property="ediBean.pol" name="pol"></selectivity>
								</div>

							</div>
						</fieldset>
					</div>
				</div>
     <div class="col-sm-12 col-md-2 col-lg-2">
     </div>
     <div class="col-sm-12 col-md-8 col-lg-8">
      <fieldset>
     
       <div class="form-group">
        <label class="col-md-4 control-label">FILE</label>
        <div class="col-md-6">
         <input type="file" class="form-control btn-primary" name="excelfile"
          onchange="angular.element(this).scope().uploadFile(this)" accept=".xlsx,.xlx,.XLSX,.XLS" />
  			<a href="assets/docs/Banned_Container_Upload.xlsx" class="control-label">Download sample excel file</a>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-2 col-lg-2">
     </div>
    </div>
				<div class="text-center">
					<div class="row ">
						<div class="col-md-12 ">
							<button class="btn btn-primary" id="uploadContainers" type="button"
								ng-click="uploadContainerFile()" tooltip="Import/Export">
								Upload/Export Excel</button>
							<a id="tbPdfExport" stype="display:none"
								href="filePath/BannedContainer.xlsx" download="BannedContainer.xlsx"></a>
						</div>
					</div>
				</div>
			</form>
  </div>
 </div>
</div>


<div class="wrapper-md">
<div class="panel panel-default panel-default-form">
			<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
	     <%@include file="/views/layout/panel-header.jsp"%>
				<div class="panel-body float-left padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      	<tr>
				       		<th class="sorting width_15 text-center">VESSEL</th>
				       		<th class="sorting width_15 text-center">VOYAGE</th>
				       		<th class="sorting width_5 text-center">POL SEQUENCE</th>
				       		<th class="sorting width_15 text-center">POL</th>
				       		<th class="sorting width_15 text-center">CREATED BY</th>
				       		<th class="sorting width_15 text-center">CREATED DATE</th>
				       		<th class="sorting width_20 text-center">FILE NAME</th>
				      	</tr>
				     </thead>
				     <tbody class="dataTables-Main-Body">
				      	<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="missingcont in displayedCollection">
				       		<td class="text-center">{{missingcont.vesselcode}}</td>
				       		<td class="text-center">{{missingcont.voyageID}}</td>
				       		<td class="text-center">{{missingcont.polSequence}}</td>
				       		<td class="text-center">{{missingcont.pol}}</td>
				       		<td class="text-center">{{missingcont.createdBy}}</td>
				       		<td class="text-center">{{missingcont.createdDate}}</td>
				       		<td class="text-center">{{missingcont.filename}}</td>
				      	</tr>
				     </tbody>
				    </table>
				    <footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
				   </div>
				   
				  </div>
				  </div>
 </div>
 </div>
 
</body>
</html>