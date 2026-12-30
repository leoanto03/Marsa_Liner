<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body">
   <div class="table-responsive ">
   <div class="row">
		<div class="col-sm-12 col-md-12 col-lg-12">
			<span class ="padding-left-10">
		 		<a class="btn btn-success btn-sm" data-ng-click="helpVideo('Rate_Control','Rate Control Help')">Help video </a>	         	
		    </span>
		   
	    </div>
	</div> 
	<div class="excel"></div>
	<a id="tbbulkExport" style="display:none" href="filePath/RateControlSampleFile.xlsx" download="RateControlSampleFile.xlsx"></a>
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
      	<th rowspan=2 class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]" ng-model="selectall" ng-click="selectAll(selectall)" >
         <i></i>
        </label>
       </th>
       <th rowspan=2 class="sorting width_10" st-sort="rateControlCode">Control Code</th>
       <th rowspan=2 class="sorting width_10" st-sort="pol">POL</th>
       <th rowspan=2 class="sorting width_10" st-sort="pod">POD</th>
       <th rowspan=2 class="sorting width_10" st-sort="fromdate">From Date</th>
       <th rowspan=2 class="sorting width_10" st-sort="todate">To Date</th>
       <th rowspan=2 class="sorting width_10" st-sort="category">Category</th>
       <th colspan=2 class="width_10 text-center" st-sort="">M20</th>
          <th colspan=2 class="width_10 text-center" st-sort="">M40</th>
             <th colspan=2 class="width_10 text-center" st-sort="">M45</th>
       <th colspan=2 class="width_10 text-center" st-sort="">D20</th>
       <th colspan=2 class="width_10 text-center" st-sort="">D40</th>
       <th colspan=2 class="width_10 text-center" st-sort="">D45</th>
       <th rowspan=2 class="width_5 text-center">Action</th>
      </tr>
      <tr>
      <th class="sorting width_5" st-sort="">Floor</th>
      <th class="sorting width_5" st-sort="">Ceil</th>
       
       <th class="sorting width_5" st-sort="">Floor</th>
       <th class="sorting width_5" st-sort="">Ceil</th>
       
       <th class="sorting width_5" st-sort="">Floor</th>
       <th class="sorting width_5" st-sort="">Ceil</th>
         
        <th class="sorting width_5" st-sort="">Floor</th> 
       <th class="sorting width_5" st-sort="">Ceil</th>
       
       <th class="sorting width_5" st-sort="">Floor</th>
       <th class="sorting width_5" st-sort="">Ceil</th>
         
       <th class="sorting width_5" st-sort="">Floor</th>  
       <th class="sorting width_5" st-sort="">Ceil</th>
       
      </tr>
      
      <tr>
      <th>
      </th>
      <th>
         <input st-search="rateControlCode" placeholder="Control Code" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="pol" placeholder="POL" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="pod" placeholder="POD" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="fromdate" placeholder="From Date" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="todate" placeholder="To Date" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="category" placeholder="Category" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="m20floor" placeholder="Floor" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="m20ceil" placeholder="Ceil" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="m40floor" placeholder="Floor" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="m40ceil" placeholder="Ceil" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="m45floor" placeholder="Floor" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="m45ceil" placeholder="Ceil" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="d20floor" placeholder="Floor" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="d20ceil" placeholder="Ceil" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="d40floor" placeholder="Floor" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="d40ceil" placeholder="Ceil" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="d45floor" placeholder="Floor" class="input-sm form-control" type="search" />
        </th>
      <th>
         <input st-search="d45ceil" placeholder="Ceil" class="input-sm form-control" type="search" />
        </th>
      <th>
         
        </th>
     </tr>
      
      
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="lRateControlBean in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]" ng-model="lRateControlBean.select" ng-click="selectone(lRateControlBean.select)">
         <i></i>
        </label>
       </td>
       <td>{{lRateControlBean.rateControlCode}}</td>
       <td>{{lRateControlBean.pol}}</td>
       <td>{{lRateControlBean.pod}}</td>
       <td>{{lRateControlBean.fromdate}}</td>
       <td>{{lRateControlBean.todate}}</td>
       <td>{{lRateControlBean.category}}</td>
       
       <td style="text-align: right;">{{lRateControlBean.m20floor}}</td>
        <td style="text-align: right;">{{lRateControlBean.m20ceil}}</td>
       
       <td style="text-align: right;">{{lRateControlBean.m40floor}}</td>
        <td style="text-align: right;">{{lRateControlBean.m40ceil}}</td>
       
        <td style="text-align: right;">{{lRateControlBean.m45floor}}</td>
        <td style="text-align: right;">{{lRateControlBean.m45ceil}}</td>
      
      <td style="text-align: right;">{{lRateControlBean.d20floor}}</td>
       <td style="text-align: right;">{{lRateControlBean.d20ceil}}</td>
       
       <td style="text-align: right;">{{lRateControlBean.d40floor}}</td> 
       <td style="text-align: right;">{{lRateControlBean.d40ceil}}</td>
             
       <td style="text-align: right;">{{lRateControlBean.d45floor}}</td>      
       <td style="text-align: right;">{{lRateControlBean.d45ceil}}</td>
       
       
       <td ng-repeat="lRateControlBean in lRateControlBean.lratecontrol track by $index">{{lRateControlBean}}</td>
       <td class="width_05 td-actions text-center">
			  <security:authorize access="hasRole('${form_code}_${modify}')">
				<span>
					<i class="fa  fa-pencil text-success text" data-ng-click="editRow(lRateControlBean.rateControlCode,$index)"></i>
				</span>
			</security:authorize>
			  <security:authorize access="hasRole('${form_code}_${delete}')">
				<span>
					<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(lRateControlBean.rateControlCode,$index)"></i>
				</span>
			</security:authorize>
	  </td>
      </tr>
      <tr>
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


<script type="text/ng-template" id="rateCntrlbulkfileupload">

<div class="modal-header">Bulk File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadbulkRateCtrlFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a ng-click="downloadbulkFile()">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadBulkRateCtrlFileUpload()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>