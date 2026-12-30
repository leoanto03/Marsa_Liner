<%@ taglib prefix="security"
 uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
    	<input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" novalidate name="arform">

    <div class="row book-widget-row">
       
            <div class="col-sm-12 col-md-3 col-lg-3">
       <div class="form-group">
        <label class="col-md-4 control-label">LINE</label>
        <div class="col-md-7">
             <selectivity list="lineList" ng-model="stackdischarge.lineCode"
             property="stackdischarge.lineCode" id="lineCode"  object="lineCode"  name="lineCode"
             validation="required" friendly-name="Line Name" form-name = "ARregisterform">
             </selectivity>
        </div>
       </div>
              </div> 
                <div class="col-sm-12 col-md-3 col-lg-3">
          <div class="form-group">
        <label class="col-md-4 control-label">ROTATION NO</label>
      
         <div class="col-md-7">
           <input type="text" class="text-left form-control input-sm" name="Rotation No"
             validation="required" friendly-name="Rotation No" id="rotationNo" 
             ng-model="stackdischarge.rotationNo" >
          </div>
       </div>  
              </div> 
              
                    <div class="col-sm-12 col-md-3 col-lg-3">
       <div class="form-group">
        <label class="col-md-4 control-label">FROM DATE</label>
        <div class="col-md-7">
       <ng-bs3-datepicker data-ng-model="stackdischarge.fromDate" name="fromDate" id="fromDate"  />
      <label class="control-label"   id="fromDate" name="fromDate" >{{stackdischarge.fromDate}}</label>
        </div>
       </div>    
     </div> 
     <div class="col-sm-12 col-md-3 col-lg-3">
       <div class="form-group">
        <label class="col-md-4 control-label">TO DATE</label>
        <div class="col-md-7">
       <ng-bs3-datepicker data-ng-model="stackdischarge.toDate" name="toDate" id="toDate"  />
      <label class="control-label "  id="toDate" name="toDate" data-ng-model="stackdischarge.toDate">{{stackdischarge.toDate}}</label>
        </div>
       </div>
              </div> 

  </div>  

           <div class="form-actions">
     <div class="row">
      <div class="col-md-12 ">
        <button class="btn btn-success" type="submit" tooltip="Search"
         ng-click="onSearch(ARregister)">
         <i class="fa fa-search"></i> Submit
        </button>
       <button type="reset" class="btn btn-info" tooltip="Reset"   ng-click="reset()">
        <i class="fa fa-undo"></i>Reset
       </button>
        
        <button class="btn btn-primary" type="button" data-ng-click="exportExcel()">
        <span class="fa fa-file-excel-o"> Export Excel</span>
         <a id="containerExport" stype="display:none"
					href="filePath/StackDischarge.xls" download="StackDischarge.xls"></a>
					
					
       </button>
     
      </div>
     </div>
    </div> 
    
         <div class="panel-body " st-table="displayedCollection"
   st-safe-src="rowCollection">
   <div class="widget-body no-padding ">
    <div class="table-responsive ">
<table class="table table-striped table-hover dataTable no-footer">
								
              <thead>
             <tr>
                <th class="sorting width_5" st-sort="containertype">Rotation Number</th>
                <th class="sorting width_5" st-sort="pickup_activity">Line Code </th>
                <th class="sorting width_5" st-sort="drop_off_activity">Rev.Inv </th>
<!--                 <th class="sorting width_5" st-sort="tot">Curr.On Hire</th>
 -->                <th class="sorting width_3" st-sort="totalDays">Revenue</th>
                <th class="sorting width_3" st-sort="ave_rate">Cost</th>
                <th class="sorting width_3" st-sort="rental_rate">Difference</th>
       
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="userLogItem in displayedCollection">
   <td> {{userLogItem.rotationnumber}}</td>
       <td>{{userLogItem.linecode}}</td>
       <td>{{userLogItem.revinv}}</td>
<!--        <td>{{userLogItem.tot}}</td>
 -->   <td>{{userLogItem.revenue | number:2}}</td>       
       <td>{{userLogItem.cost | number:2}}</td>
       <td>{{userLogItem.differenece | number:2}}</td>
    
      </tr>
     </tbody>
    </table>
    </div>
    <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer>
   </div>
  </div>
  </form>
  </div>
</div>
</div>