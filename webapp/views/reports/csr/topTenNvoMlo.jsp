
<div class="bg-light lter b-b wrapper-md">
 <div class="row">
  <div class="col-sm-12 col-xs-12 col-md-12">
  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
   <!-- <ol class="breadcrumb padding-left-0">
    <li>
     <a>Reports</a>
    </li>
    <li>
     <a x-ui-sref="app.reports.csr">SSF T/S MOVES</a>
    </li>
   </ol> -->
  </div>
 </div>
</div>

<div class="wrapper-md">

 <div class="panel panel-default">
  
<div class="row">
 	 <div align="center" class="col-md-15"> 
       <div class="form-group" >
        <label class="control-label" style="float: left; width: 47%;text-align: right;padding-top: 4px;">
         Select Year
        </label>
         <div style="float: left; text-align: left;padding-left: 10px;">
         <select class="form-control input-sm"  
						 name="year" 
						 data-ng-model="year"  ng-options="year.id as year.text for year in yearList"
						data-ng-change="getList();">
						<option></option>
					</select>
		</div> 
       </div>
     </div>
    </div>
      
  <section widget-grid id="widget-grid" style="padding-top: 15px;">
   <div class="row" align="center">
      <div class="col-md-6">
	<div class="panel panel-default" style="width: 50%">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
      <th class="width_20"></th>
       <th class="width_20">NVO</th>
       <th class="width_20">{{year}}</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="nvo in nvoCollection">
      <td class="width_20">{{$index+1}}</td>
       <td class="width_20">{{nvo.nvo}}</td>
       <td class="width_20">{{nvo.value}}</td>
      </tr>
     </tbody>
    </table>
   </div>
  </div>

 </div>
	 <div class="col-md-6">
	<div class="panel panel-default" style="width: 50%">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
      <th class="width_20"></th>
       <th class="width_20">MLO</th>
       <th class="width_20">{{year}}</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="mlo in mloCollection">
      <td class="width_20">{{$index+1}}</td>
       <td class="width_20">{{mlo.mlo}}</td>
       <td class="width_20">{{mlo.value}}</td>
      </tr>
     </tbody>
    </table>
   </div>
  </div>

 </div>
      
   
  </section>
 </div>
</div>
