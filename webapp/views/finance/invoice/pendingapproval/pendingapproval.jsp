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
        <label class="col-md-4 control-label">LINE CODE</label>
        <div class="col-md-7">
             <selectivity list="lineList" ng-model="stackdischarge.lineCode"
             property="stackdischarge.linecode" id="linecode"  object="linecode"  name="linecode"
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
             validation="required" friendly-name="Rotation No" id="dischargerotation" 
             ng-model="stackdischarge.dischargerotation" >
          </div>
       </div>  
        </div> 
        
      <!--     <div class="col-sm-12 col-md-3 col-lg-3">
          <div class="form-group">
        <label class="col-md-4 control-label">STACK USAGE</label>
      
         <div class="col-md-7">
           <input type="text" class="text-left form-control input-sm" name="SATCK ID"
             validation="required" friendly-name="STACK USAGE" id="stackid" 
             ng-model="stackdischarge.stackid" >
          </div>
       </div>  
        </div>  
        
        <div class="col-sm-12 col-md-3 col-lg-3">
       <div class="form-group">
        <label class="col-md-4 control-label">VESSEL</label>
        <div class="col-md-7">
             <selectivity list="vesselList" ng-model="stackdischarge.vessel"
             property="stackdischarge.vessel" id="vessel"  object="vessel"  name="vessel"
             validation="required" friendly-name="Vessel Name" form-name = "ARregisterform">
             </selectivity>
        </div>
       </div>
              </div> 
              
              <div class="col-sm-3 col-md-4 col-lg-4">
       <div class="form-group">
        <label class="col-md-4 control-label">VOYAGE</label>
        <div class="col-md-7">
             <selectivity list="voyageList" ng-model="stackdischarge.voyage"
             property="stackdischarge.voyage" id="voyage"  object="voyage"  name="voyage"
             validation="required" friendly-name="Voyage Name" form-name = "ARregisterform">
             </selectivity>
        </div>
       </div>
              </div> 	 --> 	
 

  </div>   

           <div class="form-actions">
     <div class="row">
      <div class="col-md-12 ">
        <button class="btn btn-success" type="submit" tooltip="Search"
         ng-click="onSearchpia(ARregister)">
         <i class="fa fa-search"></i> Submit
        </button>
        
          </button>
       <button type="reset" class="btn btn-info" tooltip="Reset"   ng-click="reset()">
        <i class="fa fa-undo"></i>Reset
       </button>
        
        <button class="btn btn-primary" type="button" data-ng-click="exportExcel()">
        <span class="fa fa-file-excel-o"> Export Excel</span>
         <a id="pendingExport" stype="display:none"
					href="filePath/PendingApproval.xls" download="PendingApproval.xls"></a>
					
					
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
                <!-- <th class="sorting width_5" st-sort="containertype">Discharge Rotation</th>
                <th class="sorting width_5" st-sort="pickup_activity">Load Rotation </th>
                <th class="sorting width_5" st-sort="drop_off_activity">Line Code </th>
                <th class="sorting width_5" st-sort="curr_vessel">Load Voyage</th>
                <th class="sorting width_5" st-sort="curr_vessel">Discharge Voyage</th>
              <th class="sorting width_3" st-sort="totalDays">Stack Usage</th>
                <th class="sorting width_3" st-sort="ave_rate">Stack Invoice</th>
                <th class="sorting width_3" st-sort="rental_rate">Tues 20</th>
                                <th class="sorting width_3" st-sort="rental_rate">Tues 40</th>
                                                <th class="sorting width_3" st-sort="rental_rate">Invoice Date</th>
                                                <th class="sorting width_3" st-sort="rental_rate">Pending Days</th>
                
                                <th class="sorting width_3" st-sort="rental_rate">BC Amount</th>
                
                                <th class="sorting width_3" st-sort="rental_rate">TC Amount</th> -->
                                
         <th class="sorting width_5" st-sort="containertype">Rotation No</th>
         <th class="sorting width_5" st-sort="drop_off_activity">Line Code </th>
         <th class="sorting width_5" st-sort="pickup_activity">No. of Containers </th>
         <th class="sorting width_5" st-sort="rental_rate">Port Cost</th>
       
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="userLogItem in displayedCollection">
       <td> {{userLogItem.dischargerotation}}</td>
      <!--  <td>{{userLogItem.loadrotation}}</td> -->
       <td>{{userLogItem.linecode}}</td>
       <!-- <td>{{userLogItem.loadVoyage}}</td>
       <td>{{userLogItem.dischargeVoyage}}</td>
       <td>{{userLogItem.stackid}}</td>       
       <td>{{userLogItem.stackinvoice}}</td> -->
       <td>{{userLogItem.tues20}}</td>
       <!-- <td>{{userLogItem.tues40}}</td>
              <td>{{userLogItem.invoicedate}}</td>
       
              <td>{{userLogItem.noofdays}}</td> 
       
       <td>{{userLogItem.bcamount}}</td>-->
       <td>{{userLogItem.tcamount}}</td>
       
    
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