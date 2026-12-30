<!-- <style>
.table>tbody>tr>td, .table>tfoot>tr>td {
padding: 4px 15px;
background: #ebe9f9;
background: -moz-linear-gradient(top, #ebe9f9 0%, #d8d0ef 0%, #cec7ec 0%, #cec7ec 100%, #c1bfea 100%);
background: -webkit-gradient(linear, left top, left bottom, color-stop(0%,#ebe9f9), color-stop(0%,#d8d0ef), color-stop(0%,#cec7ec), color-stop(100%,#cec7ec), color-stop(100%,#c1bfea));
background: -webkit-linear-gradient(top, #ebe9f9 0%,#d8d0ef 0%,#cec7ec 0%,#cec7ec 100%,#c1bfea 100%);
background: -o-linear-gradient(top, #ebe9f9 0%,#d8d0ef 0%,#cec7ec 0%,#cec7ec 100%,#c1bfea 100%);
background: -ms-linear-gradient(top, #ebe9f9 0%,#d8d0ef 0%,#cec7ec 0%,#cec7ec 100%,#c1bfea 100%);
background: linear-gradient(to bottom, #ebe9f9 0%,#d8d0ef 0%,#cec7ec 0%,#cec7ec 100%,#c1bfea 100%);
filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#ebe9f9', endColorstr='#c1bfea',GradientType=0 );
}

.table > thead > tr > th, .table > tbody > tr > th, .table > tfoot > tr > th{
padding: 8px;
line-height: 1.42857143;
vertical-align: top;
border-top: 1px solid #ddd;
background: #2c539e;
background: -moz-linear-gradient(top, #2c539e 0%, #2c539e 100%);
background: -webkit-gradient(linear, left top, left bottom, color-stop(0%,#2c539e), color-stop(100%,#2c539e));
background: -webkit-linear-gradient(top, #2c539e 0%,#2c539e 100%);
background: -o-linear-gradient(top, #2c539e 0%,#2c539e 100%);
background: -ms-linear-gradient(top, #2c539e 0%,#2c539e 100%);
background: linear-gradient(to bottom, #2c539e 0%,#2c539e 100%);
filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#2c539e', endColorstr='#2c539e',GradientType=0 );
color: #fff;
}
</style> -->
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Operation</a>
    </li>
    <li>
     <a>Report</a>
    </li>
    <li>
     <a>Voyage Report</a>
    </li>
   
   </ol>
  </div>
  <div class="panel-body">
  
    <div>

  <!-- Nav tabs -->
  <ul class="nav nav-tabs" role="tablist">
    <li role="presentation" class="active"><a href ng-click="tabfunc('planner')" aria-controls="home" role="tab" data-toggle="tab">Dashboard</a></li>
    <li role="presentation"><a href  ng-click="tabfunc('utilization')" aria-controls="profile" role="tab" data-toggle="tab">Utilization and Execution</a></li>
    <li role="presentation"><a href ng-click="tabfunc('overview')" aria-controls="messages" role="tab" data-toggle="tab">Port Overview</a></li>
   
  </ul>

  <!-- Tab panes -->
  <div class="tab-content" >
    <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'planner'" >
    <br>
     <div class="font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a> Moves and Terminal Productivity</a>
    </li>
   </ol>
  </div>
 
  <div  class="row" >
  <div class="well">
    <div  class="row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <div class="font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a> Moves and Restows</a>
    </li>
   </ol>
  </div>

  
        
      <table class="table table-striped b-t b-light" >
       <tr >    
       <th colspan=1 class="width_13 text-center" style="color: black;background:#006666 " >Port</th>
        <th colspan=1 class="width_10 text-center"  style="color: black;background:#006666 ">5-Week</th>     
       <th colspan=1 class="width_10 text-center"   style="color: black;background: #006666">No Of Moves</th>
       <th colspan=1 class=" width_10 text-center"  style="color: black;background: #006666">Avg Restows</th>      
      </tr>
       <tbody ng-repeat="(trIndex, row) in linechart" id="tbody-sparkline">
       <tr   style="background-color: transparent;" >
        <td colspan=1  class="width_13 text-center" style="background: transparent;color:black">{{row.port}}</td>
        <td colspan=1 class="width_10 text-center" style="background: transparent;color:black">    
         <highchart  chart='{{get_chart("line",row.linechartdata)}}' style="height: 60px; width: 200px;"></highchart>
   </td>
       <td colspan=1 class="width_13 text-center"  style="background: transparent;color:black">{{row.noofmoves}}</td>
       <td colspan=1 class="width_10 text-center" style="background: transparent;color:black">{{row.avgRestows}}</td>       
         </tr>
       </tbody>
      </table>
     </div>
      <div class="col-sm-12 col-md-1 col-lg-1">
      </div>
     <div class="col-sm-12 col-md-3 col-lg-3">
      <div class="font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a> Moves by Port</a>
    </li>
   </ol>
    </div>
     <table class="table table-striped b-t b-light">
     <tr><td style="background: white;color:black">
  
  <canvas id="doughnut" class="chart chart-doughnut"
  chart-data="data" chart-labels="labels" chart-legend="true" chart-colours="colors">
</canvas> </td>  <tr>
 </table>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
     </div>
    </div>
  
  </div>
  
  </div>
  
  <div  class="row">
  <div class="well">
  
  </div>
  
  </div>
  
  <div  class="row">
  <div class="well">
  
  </div>
  
  </div>
    
   </div>
    <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'utilization'">utilization</div>
    <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'overview'">overview</div> 
  </div>

</div>


  </div>
  </div>
  </div>
  


<div class="tab-pane fade active in padding-10 no-padding-bottom" id="s1">
                <div class="row no-space">
             
                <canvas id="line" class="chart chart-line" chart-data="data"
  chart-labels="labels" chart-legend="true" chart-series="series"
  chart-click="onClick" >
</canvas> 
           </div>

            </div>