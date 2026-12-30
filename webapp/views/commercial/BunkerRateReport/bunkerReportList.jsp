<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.border-color{
border-width: thin;
border-bottom-style: solid;
border-left-style: solid;
border-right-style: solid;
border-left-color: rgb(209, 208, 208);
border-right-color: rgb(209, 208, 208);
border-bottom-color: rgb(209, 208, 208);
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel panel-default panel-default-list">
     <%@include file="/views/layout/panel-header-form.jsp"%>
  </div>   
  <div class="panel-body">
   <form class="form-horizontal">
        <div class="row book-widget-row">
        	<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="form-group">
								<div class="col-sm-2 col-md-2 col-lg-2">
								</div>
								<div class="col-sm-6 col-md-6 col-lg-6">
									<label class="col-md-5 control-label">Fin Year</label>
									<div class="col-md-7">
										<select class="form-control input-sm"
											ng-model="bunkerreportData.finYear"
											ng-options="yr.id as yr.text for yr in finYearList"
											name="FinYear" friendly-name="FinYear" validation="required">
											<option value="">Select</option>
										</select>
									</div>
								</div>
								<div class="col-sm-2 col-md-2 col-lg-2">
								</div>
							</div>
						</fieldset>
					</div>
    <div class="col-sm-12 col-md-12 col-lg-12">
     <div class="col-sm-12 col-md-12 col-lg-12">
     
      <fieldset>
    <div ng-if="messageHeaderList.length > 0" class=" col-sm-12 col-md-12 col-lg-12">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <header id="btntoggle" data-role="heading" class="btn btn-default col-sm-12 col-md-12 col-lg-12" data-ng-click="isCollapsed = !isCollapsed">
       <div class="row">
        <a>Report Header</a>
       </div>
      </header>
      <div data-role="content" class="col-sm-12 col-md-12 col-lg-12 form-horizontal border-color" data-collapse="isCollapsed"  >
       <ul class="dragList row list-unstyled">
       <li class="col-md-3 col-sm-3 col-lg-3" >
              <div class="row" style="width: 100%" >
              <label  class="control-label col-md-9" >SELECT ALL :</label> 
           <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
            <input type="checkbox"  data-ng-click="selectAll(selectall)" 
                 data-ng-model="selectall" /><i></i> 
            </label>
           </div>
           </div>
         </li>
        <li data-ng-repeat="column in messageHeaderList" class="col-sm-3 col-md-3 col-lg-3">
         <div class="row" data-ng-drag="column.isDraggable" data-ng-drop="column.isDraggable" data-ng-drop-success="onDropComplete($index, $data,$event)"
          data-ng-drag-data="column" style="width: 100%">
          <label class="control-label col-md-9">{{column.title}} :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
            <input type="checkbox" data-ng-click="getSelectedColumn(column)" data-ng-model="column.visible" data-ng-disabled="column.isDefault" />
            <i></i>
           </label>
          </div>
         </div>
        </li>
        <li class="col-md-3 col-sm-3 col-lg-3 last-child" data-ng-drop="true" data-ng-drop-success="onDropComplete($index, $data,$event)">
         <div class="row">
          <div class="col-md-4">
           <label class="i-checks m-b-none checkbox"> </label>
          </div>
         </div>
        </li>
       </ul>
       </div>
     </div>
    </div>    
   </fieldset>
   </div>
   </div>
  </div>  
  <a id="BRExport" stype="display:none"
						href="filePath/bunkerRate.xls"
						download="bunkerRate.xls"></a>
    <div class="form-actions">
     <div class="row">
     <button id="exportXl" type="button" class="btn btn-primary btn-m"
								ng-click="exportBunkerReportData(bunkerreportData.finYear)">Export To Excel</button>
         <button class="btn btn-success" ng-click="viewReport(bunkerreportData.finYear)"><i class="fa fa-search"> </i>View Report	</button>
     </div>
    </div>
     <div class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm" data-ng-if="messageHeaderList.length > 0 && rowCollection.length>0" st-table="displayedCollection" st-safe-src="rowCollection" >
     <h3>Total Amount In USD</h3>
     <table class="table table-striped b-t b-light table-hover dataTable no-footer">
         <thead class="dataTables-Main-Head">
         <tr>
         <th class="width_6"  data-ng-repeat ="column1 in messageHeaderList1" ng-if="column1.id !='vesselName' && column1.id !='vesselOwnedName'"
          data-ng-class={hide:(!column1.visible)}>{{column1.title}}</th>
          <th class="width_6" ng-if="rowCollection[0].vesselName!=null">Vessel</th>
          <th class="width_6">Jan</th>
          <th class="width_6">Feb</th>
          <th class="width_6">Mar</th>
          <th class="width_6">Apr</th>
          <th class="width_6">May</th>
          <th class="width_6">Jun</th>
          <th class="width_6">Jul</th>
          <th class="width_6">Aug</th>
          <th class="width_6">Sep</th>
          <th class="width_6">Oct</th>
          <th class="width_6">Nov</th>
          <th class="width_6">Dec</th>
          <th class="width_6">Total</th>
         </tr>
        <!--  <tr>
         <th  data-ng-repeat ="column in columnHeader"  data-ng-class={hide:(!column.visible)}>
         <input  data-st-search="{{column.id}}" placeholder="{{column.title}}" class="input-sm form-control" type="search" />
         </th>
         </tr> -->
         </thead>
         <tbody>
     <tr data-ng-repeat ="reportObj in displayedCollection">
       <td class="width_6 padding-number-align text-left"   data-ng-repeat ="column1 in messageHeaderList1"
       ng-if="column1.id !='vesselName' && column1.id !='vesselOwnedName'"
          data-ng-class={hide:(!column1.visible)}>
          <span>{{reportObj[column1.id]}}</span>
      </td>  
       <td ng-if="reportObj.vesselName !=null">{{reportObj.vesselName}}</td>
     <td>{{reportObj.jan}}</td>
      <td>{{reportObj.feb}}</td>
      <td>{{reportObj.mar}}</td>
      <td>{{reportObj.apr}}</td>
      <td>{{reportObj.may}}</td>
      <td>{{reportObj.jun}}</td>
      <td>{{reportObj.jul}}</td>
      <td>{{reportObj.aug}}</td>
      <td>{{reportObj.sep}}</td> 
       <td>{{reportObj.oct}}</td> 
      <td>{{reportObj.nov}}</td> 
      <td>{{reportObj.dec}}</td>
      <td>{{reportObj.total}}</td>
     </tr>
     </tbody>
   </table>
  
    <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer>
    </div> 
   </form>
  </div>
 </div>
</div>
